package k0;

import android.net.ProxyProperties;

/* JADX INFO: loaded from: classes2.dex */
public class r6 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9758c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9759d = {new int[]{18, 3}, new int[]{19, 4}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 12}, new int[]{23, 13}, new int[]{80, 18}, new int[]{81, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f9760e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f9761f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f9762g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f9763h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f9764i = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f9765j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9766k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f9767l = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.x();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.u0();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r6 r6Var = r6.this;
            byte b2 = (byte) (r6Var.f9762g + 1);
            r6Var.f9762g = b2;
            if (b2 > 5) {
                l0.b0.o0(r6Var.f9763h);
                r6.this.f9762g = (byte) 0;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            if (r6.this.f9764i.equals(h0.c.f2498h)) {
                z2 = false;
            } else {
                o1.b0.i("1str=" + h0.c.f2498h);
                r6.this.f9764i = h0.c.f2498h;
                if (r6.this.f9764i == null) {
                    r6.this.f9764i = ProxyProperties.LOCAL_EXCL_LIST;
                }
                z2 = true;
            }
            if (z2) {
                r6 r6Var = r6.this;
                r6Var.g3(r6Var.f9764i);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            boolean z2;
            int i3 = u0.b.D;
            int i4 = (i3 == 8 || i3 == 9 || i3 == 10) ? 1 : 0;
            int i5 = h0.c.E;
            if (i5 == 3) {
                i2 = 2;
            } else if (i5 != 4) {
                i2 = i5 != 5 ? 0 : 4;
            } else {
                i2 = 1;
            }
            int i6 = r6.this.f9766k;
            int i7 = h0.c.E;
            if (i6 != i7) {
                r6.this.f9766k = i7;
                z2 = true;
            } else {
                z2 = false;
            }
            if (!r6.this.f9764i.equals(h0.c.f2498h)) {
                r6.this.f9764i = h0.c.f2498h;
                if (r6.this.f9764i == null) {
                    r6.this.f9764i = ProxyProperties.LOCAL_EXCL_LIST;
                }
                z2 = true;
            }
            if (z2) {
                r6 r6Var = r6.this;
                r6Var.g3(r6Var.f9764i);
            }
            z.k.s(-29, -59, 2, 0, (byte) ((i4 << 6) | 0 | 0 | 0 | 0 | i2));
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        if (pt.a()) {
            y0.g.f18089d.a(this.f9761f, 1);
            y0.g.f18090e.a(this.f9761f, 1);
            w0.e.f17810a.a(this.f9760e, 1);
            u0.c.f17369a.a(this.f9760e, 1);
            u0.c.f17388t.a(this.f9760e, 1);
            u0.c.f17387s.a(this.f9760e, 1);
            l0.b0.b(this.f9760e);
        }
        h0.d.f2525c.a(this.f9765j, 1);
        h0.d.f2523a.a(this.f9767l, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2;
        if (bArr[i2] == 1 && pt.a()) {
            int i4 = bArr[i2 + 2] & 255;
            this.f9758c = i4;
            int i5 = 0;
            while (true) {
                iArr = this.f9759d;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = this.f9758c;
                if (i6 == iArr[i5][0]) {
                    if (i6 == 0) {
                        break;
                    }
                    this.f9757b = i5;
                    break;
                }
                i5++;
            }
            if (i4 != 0) {
                if (i5 >= iArr.length || (b2 = this.f9762g) != 0) {
                    return;
                }
                this.f9762g = (byte) (b2 + 1);
                l0.b0.l0(iArr[i5][1], 0);
                l0.b0.a(this.f9763h);
                return;
            }
            int i7 = this.f9757b;
            if (i7 < iArr.length && i7 != 255) {
                l0.b0.l0(iArr[i7][1], 1);
                l0.b0.o0(this.f9763h);
                this.f9762g = (byte) 0;
            }
            this.f9757b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
        y0.g.f18089d.d(this.f9761f);
        y0.g.f18090e.d(this.f9761f);
        w0.e.f17810a.d(this.f9760e);
        u0.c.f17369a.d(this.f9760e);
        u0.c.f17388t.d(this.f9760e);
        u0.c.f17387s.d(this.f9760e);
        l0.b0.p0(this.f9760e);
        h0.d.f2525c.d(this.f9765j);
        h0.d.f2523a.d(this.f9767l);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }

    public final void g3(String str) {
        if (str == null) {
            return;
        }
        int length = str.length() <= 13 ? str.length() : 13;
        int i2 = length + 4;
        int[] iArr = new int[i2];
        iArr[0] = -29;
        iArr[1] = -125;
        iArr[2] = (byte) (length + 1);
        iArr[3] = (byte) (length | 16);
        for (int i3 = 4; i3 < i2; i3++) {
            iArr[i3] = (byte) (str.charAt(i3 - 4) & 255);
        }
        z.k.s(iArr);
    }
}
