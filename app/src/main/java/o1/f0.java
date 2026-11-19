package o1;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class f0 extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0 f16848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f16849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16850c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16851d;

    public void a(boolean z2) {
        synchronized (this) {
            this.f16851d = z2;
            if (!z2) {
                notify();
            }
        }
    }

    public synchronized void b() {
        this.f16850c = false;
        notify();
    }

    public synchronized void c() {
        this.f16848a = null;
        this.f16849b = null;
    }

    public synchronized void d(e0 e0Var, q qVar) {
        this.f16848a = e0Var;
        this.f16849b = qVar;
        start();
        notify();
    }

    public synchronized void e(q qVar) {
        this.f16849b = qVar;
        start();
        notify();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (this.f16850c) {
            synchronized (this) {
                e0 e0Var = this.f16848a;
                q qVar = this.f16849b;
                if (e0Var == null || qVar == null || this.f16851d) {
                    try {
                        try {
                            wait();
                        } catch (Exception e2) {
                            Log.e("Serial", "Exception : " + e2.getClass().getSimpleName());
                        }
                    } catch (InterruptedException unused) {
                        Log.e("Serial", "InterruptedException");
                    }
                } else {
                    if (e0Var.b()) {
                        Log.e("Serial", "perform read !!");
                    }
                    byte[] bArrD = e0Var.d();
                    if (e0Var.b()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(" received data : ");
                        sb.append((bArrD == null || bArrD.length <= 0) ? "empty!!" : b0.d(bArrD, 0, bArrD.length));
                        Log.e("Serial", sb.toString());
                    }
                    if (this.f16850c) {
                        qVar.b(bArrD);
                    }
                }
            }
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        if (!isAlive() && this.f16848a != null && this.f16849b != null) {
            super.start();
        }
    }
}
