package i1;

import android.annotation.SuppressLint;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f2684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f2685e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"UseSparseArrays"})
    public SparseArray<Boolean> f2681a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f2682b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f2683c = new int[512];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f2686f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f2687g = null;

    public abstract boolean a(int i2);

    public void b() {
        this.f2681a.clear();
        this.f2684d = null;
        this.f2686f = 0;
        this.f2685e = null;
    }

    public abstract boolean c(int i2);

    public boolean d() {
        return true;
    }

    public boolean e() {
        return false;
    }

    public abstract int[] f();

    public int g(int i2) {
        int i3 = i2 & 255;
        if (d()) {
            if (this.f2681a.size() != this.f2682b.length) {
                int size = this.f2681a.size();
                if ((this.f2682b[size] & 255) == i3) {
                    this.f2681a.put(size, Boolean.TRUE);
                    return 0;
                }
                if (this.f2681a.size() <= 0) {
                    return -2;
                }
                this.f2681a.clear();
                return g(i3);
            }
            if (j() && this.f2685e == null) {
                i(i3);
                return 0;
            }
            if (this.f2684d == null) {
                c(i3);
                return 0;
            }
            if (this.f2686f.intValue() < this.f2684d.intValue()) {
                int[] iArr = this.f2683c;
                Integer num = this.f2686f;
                this.f2686f = Integer.valueOf(num.intValue() + 1);
                iArr[num.intValue()] = i3;
                if (!e() || this.f2686f != this.f2684d) {
                    return 0;
                }
            } else if (!a(i3)) {
                b();
                return -1;
            }
        } else {
            if (this.f2686f.intValue() >= this.f2684d.intValue()) {
                return 0;
            }
            int[] iArr2 = this.f2683c;
            Integer num2 = this.f2686f;
            this.f2686f = Integer.valueOf(num2.intValue() + 1);
            iArr2[num2.intValue()] = i3;
            if (this.f2686f != this.f2684d) {
                return 0;
            }
        }
        return 1;
    }

    public void h() {
        this.f2682b = f();
    }

    public boolean i(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        this.f2685e = numValueOf;
        return numValueOf != null;
    }

    public boolean j() {
        return false;
    }
}
