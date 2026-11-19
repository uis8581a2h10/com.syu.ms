package module.canbus;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.text.Spanned;
import k0.nt;
import k0.ot;
import k0.pt;
import k0.st;
import n0.k4;
import o1.o0;

/* JADX INFO: loaded from: classes2.dex */
public class g0 extends nt {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f14176l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f14177m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f14178n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f14179o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f14180p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f14181q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f14182r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f14183s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f14184t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f14185u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f14186v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f14187w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14192c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f14193d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f14194e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f14195f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f14196g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f14197h = new d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14198i = 100;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f14199j = new e();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14200k = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f14188x = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 30, 30, 30, 30, 30, 30};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f14189y = {i.a.Theme_preferenceHeaderPanelStyle, 248, 249, 250, 251, 252, i.a.Theme_dialogTitleDecorLayout, 254, 255, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f14190z = {i.a.Theme_preferenceHeaderPanelStyle, 248, 249, 250, 251, 252, i.a.Theme_dialogTitleDecorLayout, 254, 255, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
    public static final o1.f<f> A = new o1.f<>();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 129, 1, 1);
            } else {
                z.k.s(227, 129, 1, 0);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.this.a3();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.this.c3();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1) {
                z.k.s(227, 144, 2, 38, 0);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.f9195c == 1 || pt.a()) {
                if (g0.this.f14198i > 100) {
                    g0.i3(g0.this);
                    if (g0.this.f14200k == g0.this.f14198i / 100) {
                        g0.this.f14200k = 0;
                        return;
                    }
                }
                int i2 = u0.b.f17301a0;
                int i3 = u0.b.f17315f;
                int i4 = y0.f.f18050i;
                if (i2 == 0 || i3 == 0 || i4 == 1) {
                    int unused = g0.f14177m = g0.f14188x[0];
                } else {
                    int unused2 = g0.f14177m = g0.f14188x[o0.a(y0.f.f18032c, 0, 36)];
                }
                if (g0.this.f8513a.f8825b == 1 && g0.f14176l != g0.f14177m) {
                    g0.this.J3();
                }
                if (g0.this.f8513a.f8827d == 1) {
                    if (g0.f14178n != g0.f14181q) {
                        g0.this.F3();
                    }
                    if (g0.f14179o != g0.f14182r) {
                        g0.this.H3();
                    }
                    if (g0.f14180p != g0.f14183s) {
                        g0.this.I3();
                    }
                }
                if (g0.this.f8513a.f8826c == 1) {
                    if (g0.f14184t != g0.f14186v) {
                        g0.this.G3();
                    }
                    if (g0.f14185u != g0.f14187w) {
                        g0.this.E3();
                    }
                }
            }
        }
    }

    public static class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14208c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14209d;

        public f(int i2, int i3) {
            this.f14206a = i2;
            this.f14209d = i3;
        }

        public synchronized void a(int i2) {
            this.f14207b = i2;
            if (!this.f14208c) {
                this.f14208c = true;
                o1.k.a().postDelayed(this, this.f14209d);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 160, 2, this.f14206a, this.f14207b);
            this.f14208c = false;
        }
    }

    public static void C3(int i2, int i3) {
        f fVarC = A.c(i2);
        if (fVarC != null) {
            fVarC.a(i3);
        }
    }

    public static /* synthetic */ int i3(g0 g0Var) {
        int i2 = g0Var.f14200k;
        g0Var.f14200k = i2 + 1;
        return i2;
    }

    public final void D3() {
        Z2(y0.f.f18032c);
        P2(null);
        R2(null);
    }

    public final synchronized void E3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        C3(1, f14187w);
    }

    public final synchronized void F3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        C3(3, f14181q);
    }

    public final synchronized void G3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        C3(2, f14186v);
    }

    public final synchronized void H3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        C3(5, f14182r);
    }

    public final synchronized void I3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        C3(4, f14183s);
    }

    public final synchronized void J3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        int i2 = f14176l;
        int i3 = f14177m;
        if (i2 < i3) {
            i2++;
        } else if (i2 > i3) {
            i2--;
        }
        C3(0, i2);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void P2(int[] iArr) {
        if (pt.a() || (this.f8513a.f8827d == 1 && pt.f9195c == 1)) {
            int[] iArr2 = f14189y;
            int[] iArr3 = y0.f.f18033c0;
            f14181q = iArr2[o0.a((byte) (((iArr3[0] * 18) / 20) & 255), 0, 18)];
            f14182r = iArr2[o0.a((byte) (((iArr3[1] * 18) / 20) & 255), 0, 18)];
            f14183s = iArr2[o0.a((byte) (((iArr3[2] * 18) / 20) & 255), 0, 18)];
        }
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (pt.a() || (this.f8513a.f8826c == 1 && pt.f9195c == 1)) {
            int[] iArr2 = f14190z;
            f14186v = iArr2[o0.a((byte) (((y0.f.f18056l * 18) / 16) & 255), 0, 18)];
            f14187w = iArr2[o0.a((byte) (((y0.f.f18052j * 18) / 16) & 255), 0, 18)];
        }
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 1;
        if (pt.f9195c == 3) {
            otVar.f8824a = null;
        }
        z.k.s(227, 144, 2, 65, 1);
        z.k.s(227, 144, 2, 65, 2);
        z.k.s(227, 144, 2, 65, 3);
        if (pt.f9195c == 1) {
            ot otVar2 = this.f8513a;
            otVar2.f8827d = 1;
            otVar2.f8826c = 1;
            otVar2.f8825b = 1;
            init();
            l0.b0.a(this.f14199j);
            D3();
            st.A(this.f14195f);
        }
        y0.g.f18089d.a(this.f14196g, 1);
        y0.g.f18090e.a(this.f14196g, 1);
        w0.e.f17810a.a(this.f14195f, 1);
        w0.e.f17814e.a(this.f14195f, 1);
        st.z(this.f14197h);
        u0.c.f17381m.a(this.f14194e, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b2 = bArr[i2];
        if (b2 == 16) {
            byte b3 = bArr[i2 + 2];
        }
        if (b2 == 22) {
            st.z0(1031, (((bArr[i2 + 3] & 255) << 8) | (bArr[i2 + 2] & 255)) / 16);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 65) {
            byte b4 = bArr[i2 + 2];
            if (b4 == 1) {
                byte b5 = bArr[i2 + 3];
                st.z0(101, (b5 >> 7) & 1);
                st.z0(102, (b5 >> 6) & 1);
                st.z0(103, (b5 >> 5) & 1);
                st.z0(5, (b5 >> 4) & 1);
                st.z0(4, (b5 >> 3) & 1);
                st.z0(3, (b5 >> 2) & 1);
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b5 >> 1) & 1);
                    st.z0(2, (b5 >> 0) & 1);
                    return;
                } else {
                    st.z0(1, (b5 >> 0) & 1);
                    st.z0(2, (b5 >> 1) & 1);
                    return;
                }
            }
            if (b4 != 2) {
                if (b4 != 3) {
                    return;
                }
                byte b6 = bArr[i2 + 3];
                st.z0(99, (b6 >> 7) & 1);
                st.z0(100, (b6 >> 6) & 1);
                return;
            }
            int i8 = i2 + 3;
            int i9 = i2 + 4;
            st.z0(110, ((bArr[i8] << 8) & 65280) | ((bArr[i9] << 0) & 255));
            st.z0(1032, ((bArr[i8] << 8) & 65280) | ((bArr[i9] << 0) & 255));
            int i10 = i2 + 5;
            int i11 = i2 + 6;
            st.z0(1031, ((bArr[i10] << 8) & 65280) | ((bArr[i11] << 0) & 255));
            st.z0(109, ((bArr[i10] << 8) & 65280) | ((bArr[i11] << 0) & 255));
            st.z0(105, ((bArr[i2 + 7] << 8) & 65280) | ((bArr[i2 + 8] << 0) & 255));
            int i12 = i2 + 9;
            int i13 = i2 + 10;
            st.z0(113, ((bArr[i12] << 8) & 65280) | ((bArr[i13] << 0) & 255));
            int i14 = ((bArr[i12] << 8) & 65280) | ((bArr[i13] << 0) & 255);
            u0.d.A3((i14 & 128) != 0 ? 1000 - ((65535 - i14) + 1) : i14 + 1000);
            st.z0(106, ((bArr[i2 + 11] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 12] << 8) & 65280) | ((bArr[i2 + 13] << 0) & 255));
            st.z0(104, bArr[i2 + 14] & 255);
            return;
        }
        switch (b2) {
            case 32:
                byte b7 = bArr[i2 + 2];
                byte b8 = bArr[i2 + 3];
                this.f14192c = b7 & 255;
                int i15 = 0;
                while (true) {
                    iArr = this.f14193d;
                    if (i15 < iArr.length) {
                        int i16 = this.f14192c;
                        if (i16 != iArr[i15][0]) {
                            i15++;
                        } else if (i16 != 0) {
                            this.f14191b = i15;
                        }
                    }
                }
                if ((b8 & 255) == 0) {
                    int i17 = this.f14191b;
                    if (i17 < iArr.length) {
                        i4 = 255;
                        if (i17 != 255) {
                            l0.b0.l0(iArr[i17][1], 1);
                        }
                    } else {
                        i4 = 255;
                    }
                    this.f14191b = i4;
                } else if (i15 < iArr.length) {
                    l0.b0.l0(iArr[i15][1], 0);
                }
                break;
            case 33:
                byte b9 = bArr[i2 + 2];
                byte b10 = bArr[i2 + 3];
                byte b11 = bArr[i2 + 4];
                byte b12 = bArr[i2 + 5];
                byte b13 = bArr[i2 + 6];
                byte b14 = bArr[i2 + 7];
                byte b15 = bArr[i2 + 8];
                int i18 = (b14 >> 7) & 1;
                int i19 = -1;
                if (i18 == 0) {
                    st.z0(10, (b9 >> 7) & 1);
                    st.z0(11, (b9 >> 6) & 1);
                    st.z0(12, (b9 >> 5) & 1);
                    st.z0(13, (b9 >> 4) & 1);
                    st.z0(26, (b9 >> 3) & 1);
                    st.z0(14, (b9 >> 2) & 1);
                    st.z0(15, (b9 >> 1) & 1);
                    st.z0(67, (b9 >> 0) & 1);
                    st.z0(18, (b10 >> 7) & 1);
                    st.z0(19, (b10 >> 6) & 1);
                    st.z0(20, (b10 >> 5) & 1);
                    st.z0(21, b10 & DhcpPacket.DHCP_DOMAIN_NAME);
                    int i20 = b11 & 255;
                    if (i20 == 0) {
                        i6 = -2;
                    } else if (i20 != 31) {
                        i6 = (i20 <= 0 || i20 >= 18) ? -1 : ((i20 - 1) * 5) + 180;
                    } else {
                        i6 = -3;
                    }
                    st.z0(27, i6);
                    int i21 = b12 & 255;
                    if (i21 == 0) {
                        i7 = -2;
                    } else if (i21 != 31) {
                        i7 = (i21 <= 0 || i21 >= 18) ? -1 : ((i21 - 1) * 5) + 180;
                    } else {
                        i7 = -3;
                    }
                    st.z0(28, i7);
                    st.z0(54, (b13 >> 7) & 1);
                    st.z0(16, (b13 >> 6) & 1);
                    st.z0(29, (b13 >> 4) & 3);
                    st.z0(53, (b13 >> 2) & 1);
                    st.z0(30, (b13 >> 0) & 3);
                    st.z0(67, (b14 >> 6) & 1);
                    st.z0(64, (b14 >> 0) & 15);
                    if (((b14 >> 5) & 1) == 1) {
                        int i22 = b15 & 255;
                        if (i22 == 0) {
                            i19 = -2;
                        } else if (i22 == 31) {
                            i19 = -3;
                        } else if (i22 > 0 && i22 < 18) {
                            i19 = ((i22 - 1) * 5) + 180;
                        }
                        st.z0(40, i19);
                    }
                } else if (i18 == 1) {
                    st.z0(10, (b9 >> 7) & 1);
                    st.z0(11, (b9 >> 6) & 1);
                    st.z0(12, (b9 >> 5) & 1);
                    st.z0(15, (b9 >> 1) & 1);
                    st.z0(67, (b9 >> 0) & 1);
                    st.z0(18, (b10 >> 7) & 1);
                    st.z0(19, (b10 >> 6) & 1);
                    st.z0(20, (b10 >> 5) & 1);
                    st.z0(21, b10 & DhcpPacket.DHCP_DOMAIN_NAME);
                    int i23 = b11 & 255;
                    if (i23 == 0) {
                        i5 = -2;
                    } else if (i23 != 31) {
                        i5 = (i23 <= 0 || i23 >= 31) ? -1 : ((i23 - 1) * 5) + 180;
                    } else {
                        i5 = -3;
                    }
                    st.z0(27, i5);
                    int i24 = 255 & b12;
                    if (i24 == 0) {
                        i19 = -2;
                    } else if (i24 == 31) {
                        i19 = -3;
                    } else if (i24 > 0 && i24 < 31) {
                        i19 = ((i24 - 1) * 5) + 180;
                    }
                    st.z0(28, i19);
                    st.z0(54, (b13 >> 7) & 1);
                    st.z0(16, (b13 >> 6) & 1);
                    st.z0(29, (b13 >> 4) & 3);
                    st.z0(53, (b13 >> 2) & 1);
                    st.z0(30, (b13 >> 0) & 3);
                    st.z0(67, (b14 >> 6) & 1);
                    st.z0(64, (b14 >> 0) & 15);
                }
                break;
            case 34:
                u0.d.R2(d3(bArr[i2 + 2] & 255));
                u0.d.S2(d3(bArr[i2 + 3] & 255));
                u0.d.T2(d3(bArr[i2 + 4] & 255));
                u0.d.U2(d3(bArr[i2 + 5] & 255));
                break;
            case 35:
                u0.d.D2(d3(bArr[i2 + 2] & 255));
                u0.d.E2(d3(bArr[i2 + 3] & 255));
                u0.d.F2(d3(bArr[i2 + 4] & 255));
                u0.d.G2(d3(bArr[i2 + 5] & 255));
                break;
            case 36:
                byte b16 = bArr[i2 + 3];
                st.z0(0, (b16 >> 5) & 1);
                st.z0(5, (b16 >> 4) & 1);
                st.z0(4, (b16 >> 3) & 1);
                st.z0(3, (b16 >> 2) & 1);
                if (!SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b16 >> 0) & 1);
                    st.z0(2, (b16 >> 1) & 1);
                } else {
                    st.z0(1, (b16 >> 1) & 1);
                    st.z0(2, (b16 >> 0) & 1);
                }
                break;
            case 37:
                byte b17 = bArr[i2 + 2];
                int i25 = (b17 >> 1) & 1;
                st.z0(107, i25);
                st.z0(108, (b17 >> 0) & 1);
                if (pt.a()) {
                    u0.d.C2(i25);
                }
                break;
            case 38:
                st.i(bArr[i2 + 2], bArr[i2 + 3], true, 11000);
                break;
            case 39:
                byte b18 = bArr[i2 + 2];
                byte b19 = bArr[i2 + 3];
                byte b20 = bArr[i2 + 4];
                byte b21 = bArr[i2 + 5];
                byte b22 = bArr[i2 + 6];
                byte b23 = bArr[i2 + 7];
                byte b24 = bArr[i2 + 8];
                f14176l = b19 & 255;
                f14184t = b21 & 255;
                f14185u = b20 & 255;
                f14178n = b22 & 255;
                f14179o = b23 & 255;
                f14180p = b24 & 255;
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        l0.b0.o0(this.f14199j);
        st.r0(this.f14195f);
        y0.g.f18089d.d(this.f14196g);
        y0.g.f18090e.d(this.f14196g);
        w0.e.f17810a.d(this.f14195f);
        w0.e.f17814e.d(this.f14195f);
        st.q0(this.f14197h);
        u0.c.f17381m.d(this.f14194e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 114) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 198, 2, 2, 0);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 198, 2, 2, 1);
            return;
        }
        if (i2 == 2) {
            if (T2(iArr, 1)) {
                z.k.s(227, 198, 2, 0, iArr[0]);
            }
        } else {
            if (i2 != 3) {
                return;
            }
            z.k.s(227, 144, 2, 65, 1);
            z.k.s(227, 144, 2, 65, 2);
            z.k.s(227, 144, 2, 65, 3);
        }
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (pt.a() || (this.f8513a.f8825b == 1 && pt.f9195c == 1)) {
            f14177m = f14188x[o0.a(i2, 0, 36)];
        }
    }

    public void a3() {
        b3();
        int i2 = u0.b.D;
        int i3 = 0;
        if (i2 == 1) {
            int[] iArr = new int[6];
            iArr[0] = 194;
            iArr[1] = 4;
            int i4 = w0.d.f17792i;
            int i5 = w0.d.f17793j & 255;
            int i6 = w0.d.f17791h;
            if (i6 == 65536) {
                iArr[2] = 1;
            } else if (i6 == 65537) {
                iArr[2] = 2;
            } else if (i6 == 65538) {
                iArr[2] = 3;
            } else if (i6 == 0) {
                iArr[2] = 17;
            } else if (i6 == 1) {
                iArr[2] = 18;
            }
            iArr[3] = i4 & 255;
            iArr[4] = (i4 >> 8) & 255;
            iArr[5] = (i5 % 6) + 1;
            int[] iArr2 = new int[7];
            iArr2[0] = 227;
            while (i3 < 6) {
                int i7 = i3 + 1;
                iArr2[i7] = iArr[i3];
                i3 = i7;
            }
            z.k.s(iArr2);
            return;
        }
        if (i2 == 4) {
            int[] iArr3 = new int[8];
            iArr3[0] = 195;
            iArr3[1] = 6;
            if (k4.f16508b == 8) {
                iArr3[3] = o0.e.C;
                iArr3[2] = o0.e.B;
            } else {
                iArr3[2] = o0.e.C;
                iArr3[3] = o0.e.B;
            }
            iArr3[4] = 0;
            iArr3[5] = 0;
            int i8 = o0.e.f16789r;
            iArr3[6] = i8 / 60;
            iArr3[7] = i8 % 60;
            int[] iArr4 = new int[9];
            iArr4[0] = 227;
            while (i3 < 8) {
                int i9 = i3 + 1;
                iArr4[i9] = iArr3[i3];
                i3 = i9;
            }
            z.k.s(iArr4);
            return;
        }
        if (i2 != 6) {
            if (i2 != 8 && i2 != 9) {
                int[] iArr5 = {195, 6, 0, 0, 0, 0, 0, 0};
                int[] iArr6 = new int[9];
                iArr6[0] = 227;
                while (i3 < 8) {
                    int i10 = i3 + 1;
                    iArr6[i10] = iArr5[i3];
                    i3 = i10;
                }
                z.k.s(iArr6);
                return;
            }
            int i11 = u0.b.v3;
            int i12 = u0.b.u3;
            int i13 = u0.b.w3;
            int[] iArr7 = {195, 6, i11 & 255, (i11 >> 8) & 255, i12 & 255, (i12 >> 8) & 255, i13 / 60, i13 % 60};
            int[] iArr8 = new int[9];
            iArr8[0] = 227;
            while (i3 < 8) {
                int i14 = i3 + 1;
                iArr8[i14] = iArr7[i3];
                i3 = i14;
            }
            z.k.s(iArr8);
        }
    }

    public void b3() {
        int i2 = 9;
        int i3 = 48;
        switch (u0.b.D) {
            case 0:
                i2 = 0;
                break;
            case 1:
                i2 = 1;
                i3 = i2;
                break;
            case 2:
                i3 = 64;
                i2 = 5;
                break;
            case 3:
                i2 = 11;
                break;
            case 4:
                int i4 = o0.e.H;
                if (i4 == 1) {
                    i2 = 2;
                } else if (i4 != 2) {
                    i2 = i4 == 3 ? 8 : 0;
                }
                i3 = k4.f16508b != 8 ? 16 : 33;
                break;
            case 5:
                i2 = 7;
                break;
            case 6:
                i2 = 3;
                break;
            case 7:
                i2 = 6;
                i3 = 18;
                break;
            case 8:
            case 10:
                i2 = k4.f16508b == 32 ? 8 : 9;
                i3 = 17;
                break;
            case 9:
            default:
                i2 = 12;
                break;
            case 11:
            case 12:
            case 13:
            case 14:
                i2 = 0;
                i3 = i2;
                break;
        }
        z.k.s(227, 192, 2, i2, i3);
    }

    public void c3() {
        int i2 = 0;
        int[] iArr = {196, 1, y0.f.C0};
        if (y0.f.f18050i == 1 || y0.f.C0 == 0) {
            iArr[2] = iArr[2] | 128;
        }
        if (y0.f.C0 > 30) {
            iArr[2] = 30;
        }
        int[] iArr2 = new int[4];
        iArr2[0] = 227;
        while (i2 < 3) {
            int i3 = i2 + 1;
            iArr2[i3] = iArr[i2];
            i2 = i3;
        }
        z.k.s(iArr2);
    }

    public int d3(int i2) {
        if (i2 == 0) {
            return 10;
        }
        return i2 - 1;
    }

    public final void init() {
        o1.f<f> fVar = A;
        fVar.f(2, new f(2, 100));
        fVar.f(1, new f(1, 100));
        fVar.f(3, new f(3, 100));
        fVar.f(4, new f(4, 100));
        fVar.f(5, new f(5, 100));
        fVar.f(0, new f(0, 100));
    }
}
