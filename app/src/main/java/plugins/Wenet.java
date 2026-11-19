package plugins;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import u0.b;

/* JADX INFO: loaded from: classes2.dex */
public class Wenet extends BroadcastReceiver {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Wenet f17060d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17061a = "com.wedrive.android.action.WENET_SHOW";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17062b = "com.wedrive.android.action.WENET_HIDE";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17063c = false;

    public static Wenet Y() {
        if (f17060d == null) {
            f17060d = new Wenet();
        }
        return f17060d;
    }

    public void X(Context context) {
        if (this.f17063c) {
            context.unregisterReceiver(this);
        }
    }

    public void Z(Context context) {
        IntentFilter intentFilter = new IntentFilter("com.wedrive.android.action.WENET_SHOW");
        intentFilter.addAction("com.wedrive.android.action.WENET_HIDE");
        context.registerReceiver(this, intentFilter);
        this.f17063c = true;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent == null ? " " : intent.getAction();
        if ("com.wedrive.android.action.WENET_SHOW".equals(action)) {
            b.f17306c.c(3);
        } else if ("com.wedrive.android.action.WENET_HIDE".equals(action)) {
            b.f17306c.c(-1);
        }
    }
}
