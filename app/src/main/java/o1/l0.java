package o1;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f16938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f16939b;

    public void a() {
        this.f16938a = SystemClock.elapsedRealtime();
    }

    public void b() {
        this.f16938a = 0L;
    }

    public boolean c(int i2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f16939b = jElapsedRealtime;
        return jElapsedRealtime - this.f16938a >= ((long) i2);
    }
}
