/*
 * Dixegram Music Theme controller.
 * Temporary palette only: it never calls Theme.applyTheme() or writes theme preferences.
 */
package com.exteragram.messenger.player;

import android.graphics.Bitmap;
import android.util.SparseIntArray;

import org.telegram.messenger.MediaController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.audioinfo.AudioInfo;
import org.telegram.ui.ActionBar.Theme;

public final class MusicThemeController {

    private MusicThemeController() {
    }

    public static void onPlaybackChanged() {
        final MediaController media = MediaController.getInstance();
        final MessageObject message = media.getPlayingMessageObject();
        if (message == null || media.isMessagePaused() || !message.isMusic()) {
            Theme.setMusicThemeColors(null);
            return;
        }
        final Integer seed = CoverColorExtractor.getCachedSeed(message);
        if (seed != null && seed != CoverColorExtractor.NO_SEED) {
            applySeed(seed);
            return;
        }
        final AudioInfo audioInfo = media.getAudioInfo();
        final Bitmap cover = audioInfo != null ? audioInfo.getCover() : null;
        if (cover != null && !cover.isRecycled()) {
            Theme.setMusicThemeColors(null);
            CoverColorExtractor.extractBitmap(message, cover, result -> {
                if (result != CoverColorExtractor.NO_SEED) {
                    onCoverExtracted(message, result);
                } else {
                    Theme.setMusicThemeColors(null);
                }
            });
        } else {
            Theme.setMusicThemeColors(null);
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
