package com.tinywo.musicplayer.service;

import com.tinywo.musicplayer.model.Music;

/**
 * 播放进度监听�? * Created by hzwangchenyan on 2015/12/17.
 */
public interface OnPlayerEventListener {

    /**
     * 切换歌曲
     */
    void onChange(Music music);

    /**
     * 继续播放
     */
    void onPlayerStart();

    /**
     * 暂停播放
     */
    void onPlayerPause();

    /**
     * 更新进度
     */
    void onPublish(int progress);

    /**
     * 缓冲百分�?     */
    void onBufferingUpdate(int percent);
}
