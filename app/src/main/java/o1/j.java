package o1;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Handler f16899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f16900f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static j f16901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f16902h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f16903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f16904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f16905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16906d;

    public j() {
        if (f16899e == null) {
            HandlerThread handlerThread = new HandlerThread("HandlerHelper-Def");
            handlerThread.start();
            f16899e = new Handler(handlerThread.getLooper());
        }
    }

    public static j a() {
        synchronized (f16900f) {
            j jVar = f16901g;
            if (jVar == null) {
                return new j();
            }
            f16901g = jVar.f16905c;
            jVar.f16905c = null;
            f16902h--;
            return jVar;
        }
    }

    public static void b(Handler handler, Runnable runnable, long j2) {
        if (handler != null) {
            j jVarA = a();
            jVarA.f16903a = handler;
            jVarA.f16904b = runnable;
            if (j2 < 0) {
                j2 = 0;
            }
            jVarA.f16906d = j2;
            handler.post(jVarA);
        }
    }

    public static void c(Runnable runnable, long j2) {
        b(f16899e, runnable, j2);
    }

    public static void e(Handler handler, Runnable runnable) {
        if (handler != null) {
            j jVarA = a();
            jVarA.f16903a = handler;
            jVarA.f16904b = runnable;
            jVarA.f16906d = -1L;
            handler.post(jVarA);
        }
    }

    public static void f(Runnable runnable) {
        e(f16899e, runnable);
    }

    public final void d() {
        this.f16903a = null;
        this.f16904b = null;
        synchronized (f16900f) {
            int i2 = f16902h;
            if (i2 < 50) {
                this.f16905c = f16901g;
                f16901g = this;
                f16902h = i2 + 1;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        long j2 = this.f16906d;
        if (j2 < 0) {
            this.f16903a.removeCallbacks(this.f16904b);
        } else {
            this.f16903a.postDelayed(this.f16904b, j2);
        }
        d();
    }
}
