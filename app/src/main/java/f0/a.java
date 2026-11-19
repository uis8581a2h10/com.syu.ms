package f0;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f1885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1886b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1887c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1888d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1889e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RunnableC0038a f1890f;

    /* JADX INFO: renamed from: f0.a$a, reason: collision with other inner class name */
    public class RunnableC0038a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1892b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1894d;

        public RunnableC0038a(int i2, int i3, int i4) {
            this.f1891a = i2;
            this.f1893c = i3;
            this.f1894d = i4;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.i(Math.max(this.f1891a, this.f1892b), this.f1893c, this.f1894d);
        }
    }

    public a() {
        HandlerThread handlerThread = new HandlerThread("amp-work");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f1885a = handler;
        handler.postDelayed(this, 500L);
    }

    public abstract void a();

    public void b(int i2, int i3, int i4, int i5) {
        RunnableC0038a runnableC0038a = this.f1890f;
        if (runnableC0038a != null) {
            this.f1885a.removeCallbacks(runnableC0038a);
            if (i2 >= 0) {
                this.f1890f.f1891a = i2;
            }
            if (i3 >= 0) {
                this.f1890f.f1892b = i3;
            }
            RunnableC0038a runnableC0038a2 = this.f1890f;
            runnableC0038a2.f1893c = i4;
            runnableC0038a2.f1894d = i5;
        } else {
            this.f1890f = new RunnableC0038a(i2, i4, i5);
        }
        this.f1885a.postDelayed(this.f1890f, 50L);
    }

    public abstract boolean c(int i2, int[] iArr, float[] fArr, String[] strArr);

    public abstract boolean d();

    public abstract void e();

    public void f(boolean z2) {
    }

    public abstract void g();

    public abstract boolean h(y.b bVar, int i2);

    public void i(int i2, int i3, int i4) {
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1885a.removeCallbacks(this);
        boolean z2 = u0.b.f17315f == 1 && u0.b.f17301a0 == 1;
        boolean z3 = this.f1886b;
        if (z2 != z3) {
            this.f1886b = z2;
            if (z2 && !this.f1888d) {
                boolean zD = d();
                this.f1888d = zD;
                if (zD) {
                    g();
                }
            } else if (!z2 && this.f1888d) {
                a();
                this.f1888d = false;
            }
        } else if (z3 && !this.f1888d) {
            boolean zD2 = d();
            this.f1888d = zD2;
            if (zD2) {
                g();
            }
        }
        if (this.f1888d) {
            e();
        }
        this.f1885a.postDelayed(this, 300L);
    }
}
