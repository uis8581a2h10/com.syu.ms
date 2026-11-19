package b;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.ProxyProperties;
import android.os.IBinder;
import android.util.Log;
import app.App;
import java.util.HashMap;
import o1.l;
import o1.s0;
import o1.u;

/* JADX INFO: loaded from: classes.dex */
public class d implements ServiceConnection {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static HashMap<String, d> f275j = new HashMap<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f276k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f277l = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f281d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f285h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f278a = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f282e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f283f = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Runnable f286i = new c();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f288b;

        public a(String str, String str2) {
            this.f287a = str;
            this.f288b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.F0(this.f287a, this.f288b);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f290b;

        public b(String str, String str2) {
            this.f289a = str;
            this.f290b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.C0(this.f289a, this.f290b);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.a().removeCallbacks(this);
            d dVar = d.this;
            if (!dVar.f283f || dVar.f282e) {
                return;
            }
            if (u0.b.f17301a0 == 1) {
                dVar.b();
            }
            l.a().postDelayed(this, 1000L);
        }
    }

    public d(String str, String str2, String str3, long j2) {
        this.f279b = ProxyProperties.LOCAL_EXCL_LIST;
        this.f280c = null;
        this.f281d = ProxyProperties.LOCAL_EXCL_LIST;
        this.f284g = 0L;
        this.f285h = 0;
        this.f279b = str;
        this.f280c = str2;
        this.f281d = str3;
        this.f284g = j2;
        int i2 = f276k;
        int i3 = f277l;
        this.f285h = i2 - i3;
        if (j2 > 0) {
            f277l = i3 + 1;
        }
        f276k = i2 + 1;
        Log.e("Keeper", "ServiceKeeper pkg: " + str + " action: " + str3 + " ServiceKeeper Cnt:" + f276k);
    }

    public static boolean d(boolean z2, String str, String str2) {
        return e(z2, str, str2, 0L);
    }

    public static boolean e(boolean z2, String str, String str2, long j2) {
        return f(z2, str, null, str2, j2);
    }

    public static boolean f(boolean z2, String str, String str2, String str3, long j2) {
        if (("com.ucloudlink.cloudsim.framework.service".equals(str) && "com.ucloudlink.uservice".equals(str3) && !u.k0(App.c(), "com.ucloudlink.cloudsim")) || s0.t(str) || ((s0.t(str3) && s0.t(str2)) || !u.k0(App.c(), str))) {
            return false;
        }
        String strG = g(str, str2, str3);
        d dVarRemove = null;
        if (z2 && !f275j.containsKey(strG)) {
            dVarRemove = new d(str, str2, str3, j2);
        } else if (!z2 && f275j.containsKey(strG)) {
            dVarRemove = f275j.remove(strG);
        }
        if (dVarRemove != null) {
            dVarRemove.c(z2);
        }
        return f275j.containsKey(strG);
    }

    public static String g(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("|");
        if (s0.t(str2)) {
            str2 = str3;
        }
        sb.append(str2);
        return sb.toString();
    }

    public static void h(long j2, Runnable runnable) {
        if (j2 > 0) {
            l.a().postDelayed(runnable, j2);
        } else {
            runnable.run();
        }
    }

    public static boolean i(String str, String str2, String str3, boolean z2, long j2) {
        if (s0.t(str) || !((!s0.t(str3) || !s0.t(str2)) && u.k0(App.c(), str) && u.K(str, str2, str3))) {
            return false;
        }
        Log.e("Keeper", "01 startService pkg: " + str + " class: " + str2 + " action: " + str3 + " keep: " + z2 + " delay: " + j2);
        if (z2) {
            return f(true, str, str2, str3, j2);
        }
        if (s0.t(str2)) {
            h(j2, new b(str3, str));
            return true;
        }
        h(j2, new a(str, str2));
        return true;
    }

    public final void b() {
        Intent component;
        int i2 = this.f278a;
        if (i2 >= 6) {
            return;
        }
        this.f278a = i2 + 1;
        Log.e("Keeper", "ServiceKeeper pkg: " + this.f279b + " action: " + this.f281d + "  START BIND");
        if (s0.t(this.f281d)) {
            component = new Intent().setComponent(new ComponentName(this.f279b, this.f280c));
        } else {
            component = new Intent(this.f281d);
            component.setPackage(this.f279b);
            if (this.f280c != null) {
                component.setComponent(new ComponentName(this.f279b, this.f280c));
            }
        }
        App.c().bindService(component, this, 1);
    }

    public void c(boolean z2) {
        this.f283f = z2;
        if (!z2 || this.f282e) {
            if (z2 || !this.f282e) {
                return;
            }
            j();
            return;
        }
        this.f278a = 0;
        Log.e("Keeper", "ServiceKeeper pkg: " + this.f279b + " action: " + this.f281d + " keep Start!!");
        l lVarA = l.a();
        Runnable runnable = this.f286i;
        long j2 = this.f284g;
        if (j2 <= 0) {
            j2 = ((long) this.f285h) * 300;
        }
        lVarA.postDelayed(runnable, j2);
    }

    public final void j() {
        App.c().unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f282e = true;
        this.f278a = 0;
        Log.e("Keeper", "ServiceKeeper pkg: " + this.f279b + " action: " + this.f281d + "  onServiceConnected!!");
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Log.e("Keeper", "ServiceKeeper pkg: " + this.f279b + " action: " + this.f281d + "  onServiceDisconnected!!");
        this.f282e = false;
        if (this.f283f) {
            l.a().removeCallbacks(this.f286i);
            l.a().postDelayed(this.f286i, 1500L);
        }
    }
}
