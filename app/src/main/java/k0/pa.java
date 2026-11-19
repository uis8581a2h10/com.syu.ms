package k0;

import android.net.ProxyProperties;
import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class pa extends nt {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f8905r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f8906s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f8907t = 255;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f8908u = 255;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f8909v = 255;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f8910w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f8911x = 255;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8915e = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f8916f = {new int[]{3, 12}, new int[]{4, -1}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{24, -1}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f8917g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f8918h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f8919i = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8920j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f8921k = new d();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f8922l = new e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f8923m = new f();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8924n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f8925o = new g();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8926p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8927q = 2;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = pa.f8911x;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 == 13) {
                    int i4 = pa.f8908u;
                    if (i4 != 10 && i4 != 11 && i4 != 6) {
                        pa.c3();
                    }
                } else {
                    z.k.s(227, 3, 161, 128, 3, 0);
                }
                pa.f8911x = u0.b.D;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.Z1 == 1) {
                o1.u.z();
            }
            u0.b.Z1 = 0;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pa.f8908u != 3) {
                if (u0.b.m4 == 1) {
                    if (pa.f8907t == 0) {
                        pa.this.b3();
                    }
                } else if (pa.f8907t == 1) {
                    pa.this.b3();
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pa.f8908u != 3 && u0.b.m4 == 1 && !pa.this.f8920j) {
                z.k.s(227, 3, 161, 128, 3, 0);
                pa.this.f8920j = true;
            } else if (pa.this.f8920j && u0.b.m4 == 0 && pa.f8908u == 3) {
                z.k.s(227, 3, 161, 128, pa.f8909v, 0);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.a(pa.this.f8923m);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.b.f16e0 == 1) {
                st.h(1);
                l0.b0.o0(pa.this.f8923m);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 2, 10, 1, 50);
            if (n0.k4.f16508b == 31 && pt.f9191a == 65853 && u0.b.f17352r0 == 0 && pa.f8910w == 0 && u0.b.C != 13 && o1.u.S(a.b.Q)) {
                o1.u.k();
            }
        }
    }

    public static int a3(int i2) {
        if (i2 >= 255) {
            return 10;
        }
        return (i2 * 10) / 255;
    }

    public static void c3() {
        z.k.s(227, 2, 42, 50, 1);
        z.k.s(227, 2, 42, 50, 0);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void N2() {
        y0.f.C0 = 36;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (i3(iArr, 2)) {
            switch (iArr[0]) {
                case 33:
                    if ((iArr[1] != 0 && pt.f9203g[10] != 1) || (iArr[1] == 0 && pt.f9203g[10] == 1)) {
                        f3(1, 1);
                        f3(1, 0);
                        break;
                    }
                    break;
                case 34:
                    if ((iArr[1] != 0 && pt.f9203g[11] != 1) || (iArr[1] == 0 && pt.f9203g[11] == 1)) {
                        f3(2, 1);
                        f3(2, 0);
                        break;
                    }
                    break;
                case 35:
                    if ((iArr[1] != 0 && pt.f9203g[13] != 1) || (iArr[1] == 0 && pt.f9203g[13] == 1)) {
                        f3(4, 1);
                        f3(4, 0);
                        break;
                    }
                    break;
                case 36:
                    if ((iArr[1] != 0 && pt.f9203g[65] != 1) || (iArr[1] == 0 && pt.f9203g[65] == 1)) {
                        f3(5, 1);
                        f3(5, 0);
                        break;
                    }
                    break;
                case 37:
                    if ((iArr[1] != 0 && pt.f9203g[16] != 1) || (iArr[1] == 0 && pt.f9203g[16] == 1)) {
                        f3(6, 1);
                        f3(6, 0);
                        break;
                    }
                    break;
                case 38:
                    if ((iArr[1] != 0 && pt.f9203g[12] != 2) || (iArr[1] == 0 && pt.f9203g[12] == 2)) {
                        f3(7, 1);
                        f3(7, 0);
                        break;
                    }
                    break;
                case 39:
                    if (iArr[1] == -2) {
                        f3(12, 1);
                        f3(12, 0);
                    } else if (iArr[1] == -1) {
                        f3(11, 1);
                        f3(11, 0);
                    }
                    break;
                case 41:
                    if (iArr[1] != 0) {
                        f3(13, 1);
                        f3(13, 0);
                    } else {
                        f3(14, 1);
                        f3(14, 0);
                    }
                    break;
                case 42:
                    if (iArr[1] != 0) {
                        f3(15, 1);
                        f3(15, 0);
                    } else {
                        f3(16, 1);
                        f3(16, 0);
                    }
                    break;
            }
        }
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8835l = 1;
        otVar.f8830g = 0;
        otVar.f8838o = 1;
        if (o1.q0.v()) {
            st.z(this.f8925o);
        }
        if (n0.k4.f16508b == 31 && pt.f9191a == 65853) {
            z.c.f18181e.a(this.f8918h, 1);
        }
        if (pt.a()) {
            st.z(this.f8917g);
        }
        u0.b.b4 = true;
        ot otVar2 = this.f8513a;
        otVar2.f8825b = 1;
        otVar2.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42};
        if (g.e.a() == 7) {
            if (a.f.v() != null) {
                a.f.v().a(true);
            }
            n0.k4.f16510d.g3(true);
            y0.h.V(4);
            u0.c.G.a(this.f8921k, 1);
            u0.c.f17381m.a(this.f8922l, 1);
            if (App.c().getResources().getConfiguration().orientation != 1) {
                this.f8513a.f8832i = 1;
            } else {
                this.f8513a.f8832i = 0;
            }
        } else {
            u0.c.G.a(this.f8919i, 1);
        }
        switch (pt.f9191a) {
            case 317:
                j3(43);
                break;
            case 65853:
                j3(44);
                break;
            case 131389:
            case 196925:
            case 393533:
            case 459069:
                j3(44);
                break;
            case 262461:
            case 327997:
                j3(21);
                break;
            case 524605:
                if (App.c().getResources().getConfiguration().orientation == 1) {
                    this.f8513a.f8824a = new String[]{"com.syu.canbus"};
                } else {
                    this.f8513a.f8824a = null;
                }
                this.f8513a.f8840q = 1;
                j3(36);
                break;
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == -81) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            f8907t = (b3 >> 6) & 1;
            int i4 = f8908u;
            int i5 = b4 & 255;
            if (i4 != i5) {
                f8909v = i4;
                f8908u = i5;
                return;
            }
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 43) {
            if (pt.a()) {
                int i6 = i2 + 2;
                if (bArr[i6] == 1) {
                    int i7 = i2 + 3;
                    if (bArr[i7] != 0) {
                        if ((bArr[i7] & 255) < 128) {
                            u0.d.O1();
                            return;
                        } else {
                            u0.d.M1();
                            return;
                        }
                    }
                }
                if (bArr[i6] == 2 || bArr[i6] == 3) {
                    int i8 = i2 + 3;
                    if (bArr[i8] != 0) {
                        if ((bArr[i8] & 255) < 128) {
                            u0.d.I1();
                            return;
                        } else {
                            u0.d.B1();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (b2 == 65) {
            if (pt.a()) {
                u0.d.R2(a3(bArr[i2 + 2] & 255));
                u0.d.S2(a3(bArr[i2 + 3] & 255));
                u0.d.T2(a3(bArr[i2 + 4] & 255));
                u0.d.U2(a3(bArr[i2 + 5] & 255));
                u0.d.D2(a3(bArr[i2 + 6] & 255));
                u0.d.E2(a3(bArr[i2 + 7] & 255));
                u0.d.F2(a3(bArr[i2 + 8] & 255));
                u0.d.G2(a3(bArr[i2 + 9] & 255));
                return;
            }
            return;
        }
        if (b2 == 17) {
            int i9 = (bArr[i2 + 2] >> 2) & 1;
            if (f8910w != i9) {
                f8910w = i9;
                if (u0.b.f17352r0 == 0) {
                    if (f8910w != 0) {
                        if (o1.u.S(a.b.Q)) {
                            this.f8912b = true;
                        } else {
                            this.f8912b = false;
                            o1.u.f(a.b.R);
                        }
                    } else if (!this.f8912b && u0.b.C != 13 && o1.u.S(a.b.Q)) {
                        o1.u.k();
                    }
                }
            }
            if (pt.a()) {
                byte b5 = bArr[i2 + 4];
                byte b6 = bArr[i2 + 5];
                this.f8914d = b5 & 255;
                int i10 = 0;
                while (true) {
                    iArr = this.f8916f;
                    if (i10 >= iArr.length) {
                        break;
                    }
                    int i11 = this.f8914d;
                    if (i11 == iArr[i10][0]) {
                        if (i11 == 0) {
                            break;
                        }
                        this.f8913c = i10;
                        break;
                    }
                    i10++;
                }
                int i12 = this.f8914d;
                if (i12 != 1 && i12 != 2 && i12 != 3) {
                    if ((b6 & 255) == 0) {
                        int i13 = this.f8913c;
                        if (i13 < iArr.length && i13 != 255) {
                            l0.b0.l0(iArr[i13][1], 1);
                        }
                        this.f8913c = 255;
                    } else if (i10 < iArr.length) {
                        l0.b0.l0(iArr[i10][1], 0);
                    }
                }
                st.i(bArr[i2 + 9], bArr[i2 + 8], true, 540);
                return;
            }
            return;
        }
        if (b2 == 18) {
            byte b7 = bArr[i2 + 4];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b7 >> 6) & 1);
                st.z0(2, (b7 >> 7) & 1);
            } else {
                st.z0(1, (b7 >> 7) & 1);
                st.z0(2, (b7 >> 6) & 1);
            }
            st.z0(3, (b7 >> 5) & 1);
            st.z0(4, (b7 >> 4) & 1);
            st.z0(5, (b7 >> 3) & 1);
            st.z0(0, (b7 >> 2) & 1);
            st.z0(54, (b7 >> 1) & 1);
            st.z0(80, (b7 >> 0) & 1);
            return;
        }
        if (b2 != 49) {
            if (b2 != 50) {
                return;
            }
            int i14 = i2 + 4;
            int i15 = i2 + 5;
            st.z0(99, ((bArr[i14] << 8) & 65280) | (bArr[i15] & 255));
            st.z0(1032, ((bArr[i14] << 8) & 65280) | (bArr[i15] & 255));
            st.z0(98, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] << 8) & 65280));
            return;
        }
        byte b8 = bArr[i2 + 2];
        byte b9 = bArr[i2 + 3];
        byte b10 = bArr[i2 + 4];
        byte b11 = bArr[i2 + 5];
        byte b12 = bArr[i2 + 6];
        byte b13 = bArr[i2 + 7];
        int i16 = i2 + 8;
        byte b14 = bArr[i16];
        int i17 = i2 + 9;
        byte b15 = bArr[i17];
        st.z0(10, (b8 >> 6) & 1);
        st.z0(13, (b8 >> 3) & 1);
        st.z0(62, (b8 >> 2) & 1);
        st.z0(11, (b8 >> 0) & 3);
        st.z0(12, (b9 >> 4) & 1);
        st.z0(65, (b10 >> 6) & 1);
        st.z0(16, (b10 >> 5) & 1);
        if (((b9 >> 7) & 1) == 1) {
            st.z0(30, 0);
            st.z0(32, (b10 >> 2) & 3);
        } else {
            st.z0(32, 0);
            st.z0(30, (b10 >> 2) & 3);
        }
        if (((b9 >> 6) & 1) == 1) {
            st.z0(29, 0);
            st.z0(31, (b10 >> 0) & 3);
        } else {
            st.z0(31, 0);
            st.z0(29, (b10 >> 0) & 3);
        }
        int i18 = b12 & 255;
        if (i18 == 0) {
            st.z0(18, 0);
            st.z0(20, 0);
            st.z0(19, 0);
        } else if (i18 == 1) {
            st.z0(49, 1);
            st.z0(18, 0);
            st.z0(20, 0);
            st.z0(19, 0);
        } else if (i18 == 2) {
            st.z0(18, 0);
            st.z0(20, 0);
            st.z0(19, 0);
        } else if (i18 == 3) {
            st.z0(20, 1);
            st.z0(18, 0);
            st.z0(19, 0);
        } else if (i18 == 5) {
            st.z0(19, 1);
            st.z0(20, 1);
            st.z0(18, 0);
        } else if (i18 != 6) {
            switch (i18) {
                case 11:
                    st.z0(18, 1);
                    st.z0(20, 0);
                    st.z0(19, 0);
                    break;
                case 12:
                    st.z0(18, 1);
                    st.z0(20, 1);
                    st.z0(19, 0);
                    break;
                case 13:
                    st.z0(18, 1);
                    st.z0(19, 1);
                    st.z0(20, 0);
                    break;
                case 14:
                    st.z0(18, 1);
                    st.z0(19, 1);
                    st.z0(20, 1);
                    break;
            }
        } else {
            st.z0(19, 1);
            st.z0(18, 0);
            st.z0(20, 0);
        }
        st.z0(77, b12);
        st.z0(21, b13);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b14 = bArr[i17];
            b15 = bArr[i16];
        }
        byte b16 = b14;
        byte b17 = b15;
        int i19 = b16 & 255;
        if (b16 == -2) {
            st.z0(27, -2);
        } else if (b16 == -1) {
            st.z0(27, -3);
        } else {
            st.z0(27, i19);
        }
        int i20 = b17 & 255;
        if (b17 == -2) {
            st.z0(28, -2);
        } else if (b17 == -1) {
            st.z0(28, -3);
        } else {
            st.z0(28, i20);
        }
    }

    @Override // k0.nt
    public void W2() {
        if (o1.q0.v()) {
            st.q0(this.f8925o);
        }
        z.c.f18181e.d(this.f8918h);
        u0.c.G.d(this.f8919i);
        if (pt.a()) {
            st.q0(this.f8917g);
        }
        u0.b.b4 = false;
        this.f8513a.f8825b = 0;
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 100) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (i3(iArr, 2)) {
                g3(iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (i3(iArr, 3)) {
                h3(iArr[0], iArr[1], iArr[2]);
            }
        } else if (i2 == 2) {
            if (i3(iArr, 2)) {
                f3(iArr[0], iArr[1]);
            }
        } else if (i2 == 3) {
            if (i3(iArr, 2)) {
                z.k.s(227, 2, 42, iArr[0], iArr[1]);
            }
        } else if (i2 == 4 && i3(iArr, 2)) {
            z.k.s(227, 2, 43, iArr[0], iArr[1]);
        }
    }

    public final void b3() {
        z.k.s(227, 2, 42, 1, 1);
        z.k.s(227, 2, 42, 1, 0);
    }

    public final void f3(int i2, int i3) {
        z.k.s(227, 2, 61, (byte) i2, (byte) i3);
    }

    public final void g3(int i2, int i3) {
        if (n0.k4.f16508b != 6) {
            if (pt.f9191a == 65853) {
                if (i3 == 53) {
                    z.k.s(227, 2, 42, 65, (byte) i2);
                    return;
                } else if (i3 == 54) {
                    z.k.s(227, 2, 42, 64, (byte) i2);
                    return;
                } else {
                    z.k.s(227, 2, 42, (byte) i3, (byte) i2);
                    return;
                }
            }
            if ((i3 == 51 || i3 == 52) && i2 == 0) {
                if (i3 == 51) {
                    int i4 = f8905r;
                    if (i4 == 255) {
                        f8905r = 0;
                    } else {
                        f8905r = i4 + 1;
                    }
                } else if (i3 == 52) {
                    int i5 = f8905r;
                    if (i5 == 0) {
                        f8905r = 255;
                    } else {
                        f8905r = i5 - 1;
                    }
                }
                z.k.s(227, 2, 43, this.f8927q, (byte) f8905r);
                return;
            }
            if ((i3 != 53 && i3 != 54) || i2 != 0) {
                z.k.s(227, 2, 42, (byte) i3, (byte) i2);
                return;
            }
            if (i3 == 53) {
                int i6 = f8906s;
                if (i6 == 255) {
                    f8906s = 0;
                } else {
                    f8906s = i6 + 1;
                }
            } else if (i3 == 54) {
                int i7 = f8906s;
                if (i7 == 0) {
                    f8906s = 255;
                } else {
                    f8906s = i7 - 1;
                }
            }
            z.k.s(227, 2, 43, this.f8926p, (byte) f8906s);
            return;
        }
        if (pt.f9191a != 317) {
            if (i3 == 53 || i3 == 51) {
                z.k.s(227, 2, 42, 65, (byte) i2);
                return;
            } else if (i3 == 54 || i3 == 52) {
                z.k.s(227, 2, 42, 64, (byte) i2);
                return;
            } else {
                z.k.s(227, 2, 42, (byte) i3, (byte) i2);
                return;
            }
        }
        if ((i3 == 51 || i3 == 52) && i2 == 0) {
            if (i3 == 51) {
                int i8 = f8905r;
                if (i8 == 255) {
                    f8905r = 0;
                } else {
                    f8905r = i8 + 1;
                }
            } else if (i3 == 52) {
                int i9 = f8905r;
                if (i9 == 0) {
                    f8905r = 255;
                } else {
                    f8905r = i9 - 1;
                }
            }
            z.k.s(227, 2, 43, this.f8927q, (byte) f8905r);
            return;
        }
        if ((i3 != 53 && i3 != 54) || i2 != 0) {
            z.k.s(227, 2, 42, (byte) i3, (byte) i2);
            return;
        }
        if (i3 == 53) {
            int i10 = f8906s;
            if (i10 == 255) {
                f8906s = 0;
            } else {
                f8906s = i10 + 1;
            }
        } else if (i3 == 54) {
            int i11 = f8906s;
            if (i11 == 0) {
                f8906s = 255;
            } else {
                f8906s = i11 - 1;
            }
        }
        z.k.s(227, 2, 43, this.f8926p, (byte) f8906s);
    }

    public final void h3(int i2, int i3, int i4) {
        int i5 = pt.f9191a;
        if (i5 != 65853 && i5 != 131389 && i5 != 196925 && i5 != 327997 && i5 != 262461 && i5 != 393533 && i5 != 524605 && i5 != 459069) {
            z.k.s(227, 5, 44, (byte) i2, (byte) ((i3 >> 8) & 255), (byte) (i3 & 255), (byte) ((i4 >> 8) & 255), (byte) (i4 & 255));
            return;
        }
        a.f.p().u(ProxyProperties.LOCAL_EXCL_LIST + i2 + ":" + i3 + "/ " + i4);
        z.k.s(227, 6, 44, (byte) i2, (byte) ((i3 >> 8) & 255), (byte) (i3 & 255), (byte) ((i4 >> 8) & 255), (byte) (i4 & 255), 0);
    }

    public final boolean i3(int[] iArr, int i2) {
        return iArr != null && iArr.length >= i2;
    }

    public final void j3(int i2) {
        z.k.s(227, 2, 36, (byte) i2, 7);
    }
}
