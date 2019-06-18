package com.tinywo.musicplayer;

import android.support.v7.app.AppCompatActivity;
import android.view.KeyEvent;
import android.widget.Toast;

import java.util.Timer;
import java.util.TimerTask;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;

public class BaseActivity extends AppCompatActivity {
    /*退出方法----------------------------------------------------------------*/
    //声明一个全局布尔值，默认为false
    public boolean isExit = false;

    //重写onKeyDown方法
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {//当返回键被按下时
            //调用退出方法
            exit();
        }
        return false;
    }

    //exit()退出方法
    private void exit() {
        Timer timer;//声明一个定时器
        if (!isExit) {
            isExit = true;
            Toast.makeText(BaseActivity.this, "再按一次退出", Toast.LENGTH_SHORT).show();//Toast提示
            timer = new Timer();//得到定时器
            //执行定时任务，两秒内如果没有再次按下，把isExit值恢复为false,再次按下返回键时继续判断
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    isExit = false;
                }
            }, 2000);
        } else {
            finish();
        }
    }
}
