package o1;

import android.content.SharedPreferences;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f16855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f16858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f16859e;

    public g0(String str, int i2) {
        this.f16855a = App.c().getSharedPreferences(str, 0);
        this.f16856b = i2;
        this.f16858d = new int[i2];
        this.f16859e = new String[i2];
    }

    public void a() {
        j0.f16910j.c(this);
    }

    public int b(int i2, int i3) {
        try {
            return Integer.parseInt(c(i2, Integer.toString(i3)));
        } catch (Exception e2) {
            e2.printStackTrace();
            return i3;
        }
    }

    public String c(int i2, String str) {
        return this.f16855a.getString(Integer.toString(i2), str);
    }

    public int d(int i2, int i3) {
        if (i2 < 0 || i2 >= this.f16856b) {
            return i3;
        }
        synchronized (this.f16858d) {
            if ((this.f16858d[i2] & 65535) == 0) {
                return b(i2, i3);
            }
            try {
                return Integer.parseInt(this.f16859e[i2]);
            } catch (Exception e2) {
                e2.printStackTrace();
                return i3;
            }
        }
    }

    public void e(int i2, int i3) {
        f(i2, Integer.toString(i3));
    }

    public void f(int i2, String str) {
        if (i2 < 0 || i2 >= this.f16856b) {
            return;
        }
        synchronized (this.f16858d) {
            int[] iArr = this.f16858d;
            if ((iArr[i2] & 65535) != 0) {
                iArr[i2] = iArr[i2] & (-65536);
                this.f16859e[i2] = null;
            }
        }
        if (p0.g(c(i2, null), str)) {
            return;
        }
        this.f16855a.edit().putString(Integer.toString(i2), str).commit();
    }

    public void g(int i2, int i3) {
        h(i2, Integer.toString(i3));
    }

    public void h(int i2, String str) {
        if (i2 < 0 || i2 >= this.f16856b) {
            return;
        }
        synchronized (this.f16858d) {
            int[] iArr = this.f16858d;
            if ((iArr[i2] & 65535) == 0) {
                int i3 = this.f16857c;
                iArr[i3] = 65535 & iArr[i3];
                this.f16857c = i3 + 1;
                iArr[i3] = iArr[i3] | (i2 << 16);
            }
            iArr[i2] = iArr[i2] & (-65536);
            iArr[i2] = iArr[i2] | 2;
            this.f16859e[i2] = str;
        }
    }

    public void i() {
        synchronized (this.f16858d) {
            for (int i2 = 0; i2 < this.f16857c; i2++) {
                int[] iArr = this.f16858d;
                int i3 = (iArr[i2] >> 16) & 65535;
                if ((65535 & iArr[i3]) != 0) {
                    iArr[i3] = iArr[i3] & (-65536);
                    f(i3, this.f16859e[i3]);
                    this.f16859e[i3] = null;
                }
            }
            this.f16857c = 0;
        }
    }

    public void j() {
        j0.f16910j.d(this);
        i();
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f16858d) {
            int i2 = 0;
            for (int i3 = 0; i3 < this.f16857c; i3++) {
                int[] iArr = this.f16858d;
                int i4 = (iArr[i3] >> 16) & 65535;
                int i5 = (iArr[i4] & 65535) - 1;
                if (i5 >= 0) {
                    iArr[i4] = iArr[i4] & (-65536);
                    iArr[i4] = iArr[i4] | i5;
                    if (i5 == 0) {
                        f(i4, this.f16859e[i4]);
                        this.f16859e[i4] = null;
                    } else if (i2 == i3) {
                        i2++;
                    } else {
                        iArr[i2] = 65535 & iArr[i2];
                        iArr[i2] = (i4 << 16) | iArr[i2];
                        i2++;
                    }
                }
            }
            this.f16857c = i2;
        }
    }
}
