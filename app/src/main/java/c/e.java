package c;

import android.os.Handler;
import android.os.SystemClock;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import o1.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f397b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SparseBooleanArray f399d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f396a = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SparseArray<a> f398c = new SparseArray<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f402c;

        public a(long j2, int i2) {
            this.f400a = 0L;
            this.f401b = 0L;
            this.f402c = -1;
            this.f400a = j2;
            this.f401b = j2;
            this.f402c = i2;
        }
    }

    public e() {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f399d = sparseBooleanArray;
        sparseBooleanArray.append(0, true);
        this.f397b = m.a();
    }

    public void a(int i2) {
    }

    public boolean b(int i2, int i3) {
        boolean z2;
        boolean z3 = this.f398c.size() > 0;
        a aVar = this.f398c.get(i2, null);
        int i4 = aVar == null ? -1 : aVar.f402c;
        if (i4 != i3) {
            if (i4 == 0 && i3 == 1) {
                this.f398c.delete(i2);
                if (this.f398c.size() <= 0) {
                    this.f397b.removeCallbacks(this);
                }
                if (aVar == null) {
                    return false;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime() - aVar.f401b;
                return jElapsedRealtime <= 500 ? e(i2) : d(i2, jElapsedRealtime);
            }
            if (i3 != 0 || this.f399d.size() <= 0) {
                return false;
            }
            z2 = this.f399d.size() > 1;
            this.f398c.put(i2, new a(SystemClock.elapsedRealtime(), i3));
            if (z2 && !z3) {
                this.f397b.postDelayed(this, 50L);
            }
        } else {
            if (i3 != 0) {
                return false;
            }
            z2 = this.f398c.indexOfKey(i2) >= 0;
            if (z2) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                if (jElapsedRealtime2 - aVar.f400a > 600) {
                    a(i2);
                    aVar.f400a = jElapsedRealtime2;
                }
            }
        }
        return z2;
    }

    public boolean c() {
        return this.f399d.size() > 1;
    }

    public boolean d(int i2, long j2) {
        int size = this.f399d.size();
        for (int i3 = 0; i3 <= size && i3 < 2; i3++) {
            int iKeyAt = this.f399d.keyAt(i3);
            int i4 = iKeyAt * 500;
            if (iKeyAt != 0 && j2 - ((long) i4) <= 500) {
                boolean zF = f(i2, iKeyAt);
                if (zF) {
                    this.f398c.delete(i2);
                }
                return zF;
            }
        }
        return false;
    }

    public abstract boolean e(int i2);

    public abstract boolean f(int i2, int i3);

    @Override // java.lang.Runnable
    public void run() {
        this.f397b.removeCallbacks(this);
        if (this.f398c.size() > 0) {
            this.f397b.postDelayed(this, 50L);
            int size = this.f398c.size();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            for (int i2 = 0; i2 < size; i2++) {
                if (d(this.f398c.keyAt(i2), jElapsedRealtime - this.f398c.valueAt(i2).f401b)) {
                    SparseArray<a> sparseArray = this.f398c;
                    sparseArray.remove(sparseArray.keyAt(i2));
                }
            }
        }
    }
}
