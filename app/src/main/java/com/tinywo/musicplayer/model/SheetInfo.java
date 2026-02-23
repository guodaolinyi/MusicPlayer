package com.tinywo.musicplayer.model;

import java.io.Serializable;

/**
 * 歌单信息
 * Created by wcy on 2015/12/20.
 */
public class SheetInfo implements Serializable {
    private String title;
    /**
     * #主打榜单
     * 1.新歌�?     * 2.热歌�?     * #分类榜单
     * 20.华语金曲�?     * 21.欧美金曲�?     * 24.影视金曲�?     * 23.情歌对唱�?     * 25.网络歌曲�?     * 22.经典老歌�?     * 11.摇滚�?     * #媒体榜单
     * 6.KTV热歌�?     * 8.Billboard
     * 18.Hito中文�?     * 7.叱咤歌曲�?     */
    private String type;
    private String coverUrl;
    private String music1;
    private String music2;
    private String music3;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCoverUrl() {
        return coverUrl;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public String getMusic1() {
        return music1;
    }

    public void setMusic1(String music1) {
        this.music1 = music1;
    }

    public String getMusic2() {
        return music2;
    }

    public void setMusic2(String music2) {
        this.music2 = music2;
    }

    public String getMusic3() {
        return music3;
    }

    public void setMusic3(String music3) {
        this.music3 = music3;
    }
}
