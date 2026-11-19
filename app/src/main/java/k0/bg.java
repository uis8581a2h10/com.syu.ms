package k0;

import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class bg extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3661c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f3662d = {new int[]{1, 40}, new int[]{2, 41}, new int[]{3, 42}, new int[]{4, 43}, new int[]{5, 44}, new int[]{6, 45}, new int[]{7, 0}, new int[]{8, 26}, new int[]{9, 74}, new int[]{10, 75}, new int[]{11, 22}, new int[]{12, 53}, new int[]{13, 38}, new int[]{14, 64}, new int[]{15, 29}, new int[]{16, 3}, new int[]{17, 4}, new int[]{18, 3}, new int[]{19, 4}, new int[]{20, 28}, new int[]{21, 27}, new int[]{22, 1}, new int[]{23, 1}, new int[]{24, 6}, new int[]{25, 5}, new int[]{26, 54}, new int[]{27, 25}, new int[]{28, 29}, new int[]{29, 34}, new int[]{30, 35}, new int[]{31, 32}, new int[]{32, 33}, new int[]{33, -1}, new int[]{34, -1}, new int[]{35, -1}, new int[]{36, -1}, new int[]{48, 7}, new int[]{49, 35}, new int[]{50, 31}, new int[]{51, 30}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f3663e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3664f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f3665g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f3666h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f3667i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f3668j = new e();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f3669k = new f();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bg.this.a3();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bg bgVar = bg.this;
            bgVar.f3664f = 4;
            l0.b0.b(bgVar.f3666h);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bg bgVar = bg.this;
            bgVar.f3664f--;
            bgVar.a3();
            bg bgVar2 = bg.this;
            if (bgVar2.f3664f <= 0) {
                l0.b0.p0(bgVar2.f3666h);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bg.b3();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bg.c3();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 137, 3, 1, bg.d3((byte) time.hour), bg.d3((byte) time.minute));
        }
    }

    public static void b3() {
        int[] iArr = new int[7];
        int i2 = 0;
        iArr[0] = 131;
        iArr[1] = 5;
        if (u0.b.D == 1) {
            int i3 = w0.d.f17793j & 255;
            int i4 = w0.d.f17791h;
            if (i4 != 0 && i4 != 1) {
                switch (i4) {
                    case 65536:
                        iArr[2] = 0;
                        break;
                    case 65537:
                        iArr[2] = 1;
                        break;
                    case 65538:
                        iArr[2] = 2;
                        break;
                }
            } else {
                iArr[2] = 3;
            }
            int i5 = w0.d.f17792i;
            iArr[3] = (i5 >> 8) & 255;
            iArr[4] = i5 & 255;
            iArr[5] = (i3 % 6) + 1;
            if (w0.d.f17809z != 0) {
                iArr[6] = iArr[6] | 128;
            } else {
                iArr[6] = iArr[6] & 0;
            }
        }
        int[] iArr2 = new int[8];
        iArr2[0] = 227;
        while (i2 < 7) {
            int i6 = i2 + 1;
            iArr2[i6] = iArr[i2];
            i2 = i6;
        }
        z.k.s(iArr2);
    }

    public static void c3() {
        int[] iArr = new int[9];
        int i2 = 0;
        iArr[0] = 132;
        iArr[1] = 7;
        iArr[2] = 255;
        int i3 = u0.b.D;
        if (i3 == 4) {
            iArr[3] = d3(o0.e.B / 100);
            iArr[4] = d3((o0.e.f16789r % BatchedScanSettings.MAX_INTERVAL_SEC) / 60);
            iArr[5] = d3(o0.e.f16789r % 60);
            if (o0.e.P != 0) {
                iArr[6] = iArr[6] & 48;
            } else {
                int i4 = o0.e.O;
                if (i4 == 0) {
                    iArr[6] = 0;
                } else if (i4 == 2) {
                    iArr[6] = 32;
                } else if (i4 == 3) {
                    iArr[6] = 16;
                } else if (i4 == 4) {
                    iArr[6] = 96;
                }
            }
            iArr[7] = 0;
            iArr[8] = d3(o0.e.B % 100);
        } else if (i3 == 8 || i3 == 10) {
            iArr[3] = d3(u0.b.u3 / 100);
            iArr[4] = d3((u0.b.w3 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60);
            iArr[5] = d3(u0.b.w3 % 60);
            if (u0.b.r3 == 1) {
                iArr[6] = iArr[6] & 48;
            } else {
                int i5 = u0.b.q3;
                if (i5 == 0) {
                    iArr[6] = 32;
                } else if (i5 == 2) {
                    iArr[6] = 0;
                } else if (i5 == 3) {
                    iArr[6] = 16;
                }
            }
            iArr[7] = 0;
            iArr[8] = d3(u0.b.u3 % 100);
        }
        int[] iArr2 = new int[10];
        iArr2[0] = 227;
        while (i2 < 9) {
            int i6 = i2 + 1;
            iArr2[i6] = iArr[i2];
            i2 = i6;
        }
        z.k.s(iArr2);
    }

    public static int d3(int i2) {
        return (i2 % 10) | (((i2 % 100) / 10) << 4);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f3669k);
        st.A(this.f3663e);
        u0.c.f17369a.a(this.f3663e, 1);
        y0.g.f18089d.a(this.f3665g, 1);
        y0.g.f18090e.a(this.f3665g, 1);
        st.A(this.f3667i);
        w0.e.f17810a.a(this.f3667i, 1);
        w0.e.f17814e.a(this.f3667i, 1);
        u0.c.f17387s.a(this.f3668j, 1);
        u0.c.f17388t.a(this.f3668j, 1);
        u0.c.f17389u.a(this.f3668j, 1);
        u0.c.f17390v.a(this.f3668j, 1);
        u0.c.f17386r.a(this.f3668j, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 2) {
            if (b2 != 4) {
                if (b2 != 113) {
                    return;
                }
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            byte b3 = bArr[i2 + 4];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            } else {
                st.z0(1, (b3 >> 7) & 1);
                st.z0(2, (b3 >> 6) & 1);
            }
            st.z0(3, (b3 >> 5) & 1);
            st.z0(4, (b3 >> 4) & 1);
            return;
        }
        byte b4 = bArr[i2 + 2];
        byte b5 = bArr[i2 + 3];
        this.f3661c = b4 & 255;
        int i4 = 0;
        while (true) {
            iArr = this.f3662d;
            if (i4 >= iArr.length) {
                break;
            }
            int i5 = this.f3661c;
            if (i5 == iArr[i4][0]) {
                if (i5 == 0) {
                    break;
                }
                this.f3660b = i4;
                break;
            }
            i4++;
        }
        switch (this.f3661c) {
            case 48:
                for (int i6 = 0; i6 < (b5 & 255); i6++) {
                    l0.b0.l0(7, 0);
                }
                l0.b0.l0(7, 1);
                break;
            case 49:
                for (int i7 = 0; i7 < (b5 & 255); i7++) {
                    l0.b0.l0(8, 0);
                }
                l0.b0.l0(8, 1);
                break;
            case 50:
                for (int i8 = 0; i8 < (b5 & 255); i8++) {
                    l0.b0.l0(31, 0);
                }
                l0.b0.l0(31, 1);
                break;
            case 51:
                for (int i9 = 0; i9 < (b5 & 255); i9++) {
                    l0.b0.l0(30, 0);
                }
                l0.b0.l0(30, 1);
                break;
            default:
                int i10 = b5 & 255;
                if (i10 == 1) {
                    if (i4 < iArr.length) {
                        l0.b0.l0(iArr[i4][1], 0);
                    }
                } else if (i10 == 0) {
                    int i11 = this.f3660b;
                    if (i11 < iArr.length && i11 != 255) {
                        l0.b0.l0(iArr[i11][1], 1);
                    }
                    this.f3660b = 255;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f3669k);
        st.r0(this.f3663e);
        u0.c.f17369a.d(this.f3663e);
        y0.g.f18089d.d(this.f3665g);
        y0.g.f18090e.d(this.f3665g);
        st.r0(this.f3667i);
        w0.e.f17810a.d(this.f3667i);
        w0.e.f17814e.d(this.f3667i);
        u0.c.f17387s.d(this.f3668j);
        u0.c.f17388t.d(this.f3668j);
        u0.c.f17389u.d(this.f3668j);
        u0.c.f17390v.d(this.f3668j);
        u0.c.f17386r.d(this.f3668j);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 7) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }

    public final void a3() {
        int[] iArr = new int[4];
        int i2 = 0;
        iArr[0] = 130;
        iArr[1] = 2;
        int i3 = u0.b.D;
        if (i3 == 1) {
            iArr[2] = 0;
        } else if (i3 == 2) {
            iArr[2] = 4;
        } else if (i3 == 4) {
            iArr[2] = 1;
        } else if (i3 == 5) {
            iArr[2] = 2;
        } else if (i3 == 8 || i3 == 10) {
            iArr[2] = 3;
        } else {
            iArr[2] = 8;
        }
        if (u0.b.f17301a0 != 0) {
            iArr[2] = iArr[2] | 128;
        }
        if (u0.b.f17315f == 0) {
            iArr[2] = iArr[2] & 127;
        }
        int i4 = y0.f.C0;
        iArr[3] = i4;
        if (i4 > 36) {
            iArr[3] = 36;
        }
        if (y0.f.f18050i == 1 || y0.f.C0 == 0) {
            iArr[3] = 0;
        }
        if (this.f3664f > 0) {
            iArr[3] = iArr[3] | 128;
        }
        int[] iArr2 = new int[5];
        iArr2[0] = 227;
        while (i2 < 4) {
            int i5 = i2 + 1;
            iArr2[i5] = iArr[i2];
            i2 = i5;
        }
        z.k.s(iArr2);
    }
}
