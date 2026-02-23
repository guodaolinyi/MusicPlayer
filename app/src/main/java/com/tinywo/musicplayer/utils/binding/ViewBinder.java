package com.tinywo.musicplayer.utils.binding;

import android.app.Activity;
import android.content.Context;
import android.view.View;

import java.lang.reflect.Field;

public class ViewBinder {

    public static void bind(Activity activity) {
        bind(activity, activity.getWindow().getDecorView());
    }

    public static void bind(Object target, View source) {
        Field[] fields = target.getClass().getDeclaredFields();
        if (fields != null && fields.length > 0) {
            for (Field field : fields) {
                try {
                    field.setAccessible(true);
                    if (field.get(target) != null) {
                        continue;
                    }

                    Bind bind = field.getAnnotation(Bind.class);
                    if (bind != null) {
                        String idName = bind.value();
                        Context context = source.getContext();
                        int viewId = context.getResources().getIdentifier(idName, "id", context.getPackageName());
                        if (viewId != 0) {
                            field.set(target, source.findViewById(viewId));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
