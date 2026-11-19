package o1;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Runnable f16826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16827b = false;

    public c0(Runnable runnable) {
        this.f16826a = runnable;
    }

    public void a(long j2) {
        if (this.f16827b) {
            return;
        }
        synchronized (this) {
            if (!this.f16827b) {
                this.f16827b = true;
                k.a().postDelayed(this, j2);
            }
        }
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        this.f16827b = false;
        Runnable runnable = this.f16826a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
