package plugins;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import app.App;
import c.e;
import c.f;
import java.util.ArrayList;
import java.util.Iterator;
import o1.u;
import u0.c;
import z.k;

/* JADX INFO: loaded from: classes2.dex */
public class DabDev extends BroadcastReceiver {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static ArrayList<String> f17037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static DabDev f17038g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17039a = 45;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17040b = 46;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f17041c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f17042d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17043e = false;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17044a = -1;

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = (4 == u0.b.D && u0.b.f17301a0 == 1) ? 1 : 0;
            if (this.f17044a != i2) {
                this.f17044a = i2;
                if (i2 == 1) {
                    k.s(1, 0, 212);
                } else {
                    k.s(1, 0, 211);
                }
            }
        }
    }

    public class b extends e {
        public b() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x002c  */
        @Override // c.e
        public boolean e(int i2) {
            boolean z2 = false;
            if (u0.b.D != 4) {
                return false;
            }
            Intent intent = new Intent("com.microntek.irkeyDown");
            if (i2 != 87) {
                if (i2 == 88) {
                    intent.putExtra("keyCode", DabDev.this.f17039a);
                }
                if (z2) {
                    App.c().sendBroadcast(intent);
                }
                return z2;
            }
            intent.putExtra("keyCode", DabDev.this.f17040b);
            z2 = true;
            if (z2) {
                App.c().sendBroadcast(intent);
            }
            return z2;
        }

        @Override // c.e
        public boolean f(int i2, int i3) {
            return false;
        }
    }

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        f17037f = arrayList;
        arrayList.add("com.ex.dabplayer.pad");
        f17037f.add("com.ex.yhxdabw8.pad");
        f17037f.add("com.ex.dabplayer");
        f17037f.add("com.zoulou.dab");
    }

    public static DabDev X() {
        if (f17038g == null) {
            f17038g = new DabDev();
        }
        return f17038g;
    }

    public static boolean Y(String str) {
        return f17037f.contains(str);
    }

    public static boolean Z() {
        Iterator<String> it = f17037f.iterator();
        boolean zK0 = false;
        while (it.hasNext()) {
            zK0 = u.k0(App.c(), it.next());
            if (zK0) {
                break;
            }
        }
        return zK0;
    }

    public void a0(Context context) {
        IntentFilter intentFilter = new IntentFilter("com.ex.dabplayer.pad");
        intentFilter.addAction("com.ex.yhxdabw8.pad");
        context.registerReceiver(this, intentFilter);
        this.f17043e = true;
        if (u.k0(App.c(), a.b.f25m)) {
            return;
        }
        c.f17381m.a(this.f17041c, 0);
        c.f17369a.a(this.f17041c, 1);
        f.e().k(87, this.f17042d);
        f.e().k(88, this.f17042d);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        String action = intent == null ? " " : intent.getAction();
        if (("com.ex.dabplayer.pad".equals(action) || "com.ex.yhxdabw8.pad".equals(action)) && (extras = intent.getExtras()) != null && "enter".equals(extras.getString("state"))) {
            u0.b.f17306c.c(4);
        }
    }
}
