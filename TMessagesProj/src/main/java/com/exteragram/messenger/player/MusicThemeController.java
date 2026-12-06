/*
 * Dixegram Music Theme controller.
 * Temporary palette only: it never calls Theme.applyTheme() or writes theme preferences.
 */
package com.exteragram.messenger.player;

import android.graphics.Bitmap;
import android.util.SparseIntArray;

import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.audioinfo.AudioInfo;
import org.telegram.ui.ActionBar.Theme;

public final class MusicThemeController {

    private static MessageObject requestedMessage;
    private static final ImageReceiver artworkReceiver = new ImageReceiver();

    static {
        artworkReceiver.setDelegate((receiver, set, thumb, memCache) -> {
            final MessageObject message = requestedMessage;
            if (set && message != null && message == MediaController.getInstance().getPlayingMessageObject()
                    && receiver.hasBitmapImage()) {
                CoverColorExtractor.extract(message, receiver, seed -> onCoverExtracted(message, seed));
            }
        });
    }

    private MusicThemeController() {
    }

    public static void onPlaybackChanged() {
        final MediaController media = MediaController.getInstance();
        final MessageObject message = media.getPlayingMessageObject();
        if (message == null || media.isMessagePaused() || !message.isMusic()) {
            requestedMessage = null;
            artworkReceiver.setImageBitmap((Bitmap) null);
            Theme.setMusicThemeColors(null);
            return;
        }
        if (requestedMessage != message) {
            requestedMessage = message;
            artworkReceiver.setImageBitmap((Bitmap) null);
        }
        final Integer seed = CoverColorExtractor.getCachedSeed(message);
        if (seed != null && seed != CoverColorExtractor.NO_SEED) {
            applySeed(seed);
            return;
        }
        Theme.setMusicThemeColors(null);
        final AudioInfo audioInfo = media.getAudioInfo();
        final Bitmap cover = audioInfo != null ? audioInfo.getCover() : null;
        if (cover != null && !cover.isRecycled()) {
            CoverColorExtractor.extractBitmap(message, cover, result -> {
                if (result != CoverColorExtractor.NO_SEED) {
                    onCoverExtracted(message, result);
                }
            });
            return;
        }
        if (PlayerCovers.setCover(artworkReceiver, message, 360, true) && artworkReceiver.hasBitmapImage()) {
            CoverColorExtractor.extract(message, artworkReceiver, seed -> onCoverExtracted(message, seed));
        }
    }

    public static void onCoverExtracted(MessageObject message, int seed) {
        final MediaController media = MediaController.getInstance();
        if (message == null || message != media.getPlayingMessageObject() || media.isMessagePaused()
                || !message.isMusic() || seed == CoverColorExtractor.NO_SEED) {
            return;
        }
        applySeed(seed);
    }

    private static void applySeed(int seed) {
        final PlayerColors colors = PlayerColors.fromSeed(seed, Theme.isCurrentThemeDark());
        final SparseIntArray overrides = colors.buildOverrides();
        Theme.setMusicThemeColors(overrides);
    }
}
