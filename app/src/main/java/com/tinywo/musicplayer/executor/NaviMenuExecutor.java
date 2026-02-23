package com.tinywo.musicplayer.executor;

import android.content.Intent;
import android.support.v7.app.AlertDialog;
import android.view.MenuItem;

import com.tinywo.musicplayer.R;
import com.tinywo.musicplayer.activity.AboutActivity;
import com.tinywo.musicplayer.activity.MusicActivity;
import com.tinywo.musicplayer.activity.SettingActivity;
import com.tinywo.musicplayer.constants.Actions;
import com.tinywo.musicplayer.service.PlayService;
import com.tinywo.musicplayer.service.QuitTimer;
import com.tinywo.musicplayer.storage.preference.Preferences;
import com.tinywo.musicplayer.utils.ToastUtils;

/**
 * 导航菜单执行�? * Created by hzwangchenyan on 2016/1/14.
 */
public class NaviMenuExecutor {
    private MusicActivity activity;

    public NaviMenuExecutor(MusicActivity activity) {
        this.activity = activity;
    }

    public boolean onNavigationItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.action_setting) {
            startActivity(SettingActivity.class);
            return true;
        } else if (itemId == R.id.action_night) {
            nightMode();
        } else if (itemId == R.id.action_timer) {
            timerDialog();
            return true;
        } else if (itemId == R.id.action_exit) {
            activity.finish();
            PlayService.startCommand(activity, Actions.ACTION_STOP);
            return true;
        } else if (itemId == R.id.action_about) {
            startActivity(AboutActivity.class);
            return true;
        }
        return false;
    }

    private void startActivity(Class<?> cls) {
        Intent intent = new Intent(activity, cls);
        activity.startActivity(intent);
    }

    private void nightMode() {
        Preferences.saveNightMode(!Preferences.isNightMode());
        activity.recreate();
    }

    private void timerDialog() {
        new AlertDialog.Builder(activity)
                .setTitle(R.string.menu_timer)
                .setItems(activity.getResources().getStringArray(R.array.timer_text), (dialog, which) -> {
                    int[] times = activity.getResources().getIntArray(R.array.timer_int);
                    startTimer(times[which]);
                })
                .show();
    }

    private void startTimer(int minute) {
        QuitTimer.get().start(minute * 60 * 1000);
        if (minute > 0) {
            ToastUtils.show(activity.getString(R.string.timer_set, String.valueOf(minute)));
        } else {
            ToastUtils.show(R.string.timer_cancel);
        }
    }
}
