package com.tinywo.musicplayer.executor;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.tinywo.musicplayer.activity.PlaylistActivity;
import com.tinywo.musicplayer.model.Music;
import com.tinywo.musicplayer.service.AudioPlayer;
import com.tinywo.musicplayer.service.OnPlayerEventListener;
import com.tinywo.musicplayer.utils.CoverLoader;
import com.tinywo.musicplayer.utils.binding.Bind;
import com.tinywo.musicplayer.utils.binding.ViewBinder;

import com.tinywo.musicplayer.R;

/**
 * Created by hzwangchenyan on 2018/1/26.
 */
public class ControlPanel implements View.OnClickListener, OnPlayerEventListener {
    @Bind("iv_play_bar_cover")
    private ImageView ivPlayBarCover;
    @Bind("tv_play_bar_title")
    private TextView tvPlayBarTitle;
    @Bind("tv_play_bar_artist")
    private TextView tvPlayBarArtist;
    @Bind("iv_play_bar_play")
    private ImageView ivPlayBarPlay;
    @Bind("iv_play_bar_next")
    private ImageView ivPlayBarNext;
    @Bind("v_play_bar_playlist")
    private ImageView vPlayBarPlaylist;
    @Bind("pb_play_bar")
    private ProgressBar mProgressBar;

    public ControlPanel(View view) {
        ViewBinder.bind(this, view);
        ivPlayBarPlay.setOnClickListener(this);
        ivPlayBarNext.setOnClickListener(this);
        vPlayBarPlaylist.setOnClickListener(this);
        onChange(AudioPlayer.get().getPlayMusic());
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.iv_play_bar_play) {
            AudioPlayer.get().playPause();
        } else if (id == R.id.iv_play_bar_next) {
            AudioPlayer.get().next();
        } else if (id == R.id.v_play_bar_playlist) {
            Context context = vPlayBarPlaylist.getContext();
            Intent intent = new Intent(context, PlaylistActivity.class);
            context.startActivity(intent);
        }
    }

    @Override
    public void onChange(Music music) {
        if (music == null) {
            return;
        }
        Bitmap cover = CoverLoader.get().loadThumb(music);
        ivPlayBarCover.setImageBitmap(cover);
        tvPlayBarTitle.setText(music.getTitle());
        tvPlayBarArtist.setText(music.getArtist());
        ivPlayBarPlay.setSelected(AudioPlayer.get().isPlaying() || AudioPlayer.get().isPreparing());
        mProgressBar.setMax((int) music.getDuration());
        mProgressBar.setProgress((int) AudioPlayer.get().getAudioPosition());
    }

    @Override
    public void onPlayerStart() {
        ivPlayBarPlay.setSelected(true);
    }

    @Override
    public void onPlayerPause() {
        ivPlayBarPlay.setSelected(false);
    }

    @Override
    public void onPublish(int progress) {
        mProgressBar.setProgress(progress);
    }

    @Override
    public void onBufferingUpdate(int percent) {
    }
}
