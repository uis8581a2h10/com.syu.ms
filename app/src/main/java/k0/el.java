package k0;

import android.os.SystemProperties;
import android.text.Spanned;

/* JADX INFO: loaded from: classes2.dex */
public class el extends nt {
    public static int K = 0;
    public static int L = 0;
    public static int M = 8;
    public static int N = 1;
    public static int O = 1;
    public static int P = 1;
    public static int Q = 255;
    public static e.e.a R = new e.e.a(0, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4877c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4878d = {new int[]{1, 34}, new int[]{2, 35}, new int[]{3, 32}, new int[]{4, 33}, new int[]{5, 82}, new int[]{6, 81}, new int[]{7, 80}, new int[]{8, 5}, new int[]{9, -1}, new int[]{10, -1}, new int[]{11, -1}, new int[]{12, 6}, new int[]{13, 55}, new int[]{14, 1}, new int[]{15, 38}, new int[]{16, 2}, new int[]{17, 18}, new int[]{18, 26}, new int[]{19, 50}, new int[]{20, 13}, new int[]{21, 7}, new int[]{22, 8}, new int[]{23, 3}, new int[]{24, 4}, new int[]{25, 16}, new int[]{26, 12}, new int[]{27, 11}, new int[]{28, 28}, new int[]{29, 27}, new int[]{30, 34}, new int[]{31, 35}, new int[]{32, 32}, new int[]{33, 33}, new int[]{34, 0}, new int[]{35, 58}, new int[]{36, -1}, new int[]{49, 40}, new int[]{50, 41}, new int[]{51, 42}, new int[]{52, 43}, new int[]{53, 44}, new int[]{54, 45}, new int[]{55, 46}, new int[]{56, 47}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4879e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4880f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4881g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4882h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4883i = 5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4884j = 6;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o1.g0 f4885k = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4886l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4887m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4888n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4889o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4890p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4891q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4892r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4893s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f4894t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4895u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4896v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Runnable f4897w = new d();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Runnable f4898x = new e();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f4899y = new f();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public o1.p f4900z = new g();
    public boolean A = false;
    public boolean B = false;
    public boolean C = false;
    public Runnable D = new h();
    public Runnable E = new i();
    public byte F = 5;
    public Runnable G = new j();
    public Runnable H = new k();
    public Runnable I = new a();
    public Runnable J = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            el elVar = el.this;
            if (elVar.f4891q) {
                o1.x.x(pt.f9201f, 1038, elVar.f4890p);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            el elVar = el.this;
            byte b2 = (byte) (elVar.F - 1);
            elVar.F = b2;
            if (b2 > 0) {
                z.k.s(227, 0, 97, 1, 1);
            } else {
                l0.b0.p0(elVar.J);
                el.this.F = (byte) 5;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            el elVar = el.this;
            elVar.f4893s = y0.f.Q0;
            int i2 = u0.b.D;
            if (i2 == 13 || i2 == 0) {
                boolean z2 = true;
                if (y0.f.T0 != 1 && y0.f.Q0 != 1) {
                    z2 = false;
                }
                elVar.b3(z2);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            el elVar = el.this;
            int i2 = elVar.f4895u;
            int i3 = u0.b.m4;
            if (i2 != i3) {
                elVar.f4895u = i3;
                int i4 = u0.b.D;
                if (i4 == 13 || i4 == 0) {
                    int i5 = u0.b.m4;
                    if (i5 != 0) {
                        if (i5 == 1) {
                            elVar.b3(true);
                        }
                    } else if (y0.f.Q0 == 0) {
                        elVar.b3(false);
                    }
                }
                int i6 = u0.b.m4;
                if (i6 == 0) {
                    if (el.this.f4896v) {
                        z.k.s(227, 0, 103, 3, 0, 0, 128);
                        el.this.f4896v = false;
                        return;
                    }
                    return;
                }
                if (i6 == 1 && o1.u.S(a.b.Q)) {
                    z.k.s(227, 0, 103, 3, 1, 0, 128);
                    el.this.f4896v = true;
                }
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            int i3 = el.Q;
            int i4 = u0.b.D;
            if (i3 != i4) {
                if (i4 != 0 && i4 != 13 && ((i2 = el.Q) == 0 || i2 == 13)) {
                    if (el.O == 0) {
                        z.k.s(227, 0, 110, 4, 0, el.M, 0, 0);
                    }
                    el.this.b3(false);
                }
                el.Q = u0.b.D;
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.f17327j;
            if (i2 == 1) {
                z.k.s(227, 0, 103, 3, 1, 0, 0);
            } else if (i2 == 0) {
                z.k.s(227, 0, 103, 3, 1, 0, 128);
            }
        }
    }

    public class g implements o1.p {
        public g() {
        }

        @Override // o1.p
        public void d(Object obj) {
            if (obj == null) {
                return;
            }
            e.e.a unused = el.R = (e.e.a) obj;
            if (u0.b.f17352r0 != 1 || u0.b.f17342o != 1) {
                if (el.this.f4886l == 0 && !o1.u.S(a.b.Q) && el.R.f1663a == 0) {
                    z.k.s(227, 0, 103, 3, 1, 0, 128);
                    return;
                }
                return;
            }
            if (el.R.f1663a == 0) {
                z.k.s(227, 0, 107, 6, 1, (el.R.f1664b >> 8) & 255, el.R.f1664b & 255, (el.R.f1665c >> 8) & 255, el.R.f1665c & 255, 1);
            } else if (el.R.f1663a == 1) {
                z.k.s(227, 0, 107, 6, 1, (el.R.f1664b >> 8) & 255, el.R.f1664b & 255, (el.R.f1665c >> 8) & 255, el.R.f1665c & 255, 0);
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (el.P == 0) {
                int i2 = h0.c.E;
                if (i2 == 3 || i2 == 4 || i2 == 5) {
                    if (o1.u.S(a.b.Q)) {
                        z.k.s(227, 0, 103, 3, 1, 0, 128);
                        el.this.b3(true);
                        el.this.C = true;
                        return;
                    }
                    return;
                }
                if (el.this.C) {
                    if (!o1.u.S(a.b.Q)) {
                        o1.u.f(a.b.R);
                        el.this.b3(false);
                    }
                    el.this.C = false;
                }
            }
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            el.this.a3(u0.b.N3);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(el.this.J);
            el.this.F = (byte) 5;
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(el.this.I);
        }
    }

    @Override // k0.nt
    public int[] K2() {
        return new int[]{8, 8};
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8835l = 1;
        o1.y yVar = u0.c.f17381m;
        yVar.a(this.G, 1);
        yVar.a(this.H, 1);
        z.k.s(227, 0, 97, 1, 1);
        z.k.s(227, 0, 104, 2, 1, 0);
        y0.g.f18105t.a(this.f4894t, 1);
        u0.c.G.a(this.f4897w, 1);
        u0.c.f17369a.a(this.f4898x, 1);
        u0.c.f17382n.a(this.f4899y, 1);
        u0.c.f17392x.a(this.E, 1);
        e.e.f1662e.a(this.f4900z);
        h0.d.f2523a.a(this.D, 1);
        this.f4885k.a();
        l3(this.f4885k.b(5, 0));
        m3(this.f4885k.b(3, 0));
        n3(this.f4885k.b(4, 0));
        o3(this.f4885k.b(6, 0));
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int[][] iArr;
        int i5;
        if (bArr[i2] != 0) {
            return;
        }
        int i6 = bArr[i2 + 1] & 255;
        if (i6 == 18) {
            this.F = (byte) 0;
            st.M(new String(bArr, i2 + 3, i3 - 3));
            return;
        }
        if (i6 == 19) {
            st.z0(99, bArr[i2 + 3] & 255);
            int i7 = i2 + 7;
            st.z0(98, bArr[i7] & 255);
            this.f4888n = bArr[i7] & 255;
            int i8 = i2 + 4;
            if ((bArr[i8] & 255) == 1) {
                st.z0(122, 0);
                this.f4890p = 0;
            } else if ((bArr[i8] & 255) == 0) {
                st.z0(122, 1);
                this.f4890p = 1;
            }
            this.f4891q = true;
            st.z0(118, bArr[i2 + 5] & 255);
            st.z0(119, bArr[i2 + 6] & 255);
            st.z0(120, bArr[i2 + 8] & 255);
            st.z0(121, 255 & bArr[i2 + 9]);
            int i9 = i2 + 10;
            st.z0(127, (bArr[i9] >> 6) & 1);
            st.z0(128, (bArr[i9] >> 7) & 1);
            return;
        }
        if (i6 == 21) {
            this.f4886l = bArr[i2 + 3] & 255;
            return;
        }
        if (i6 != 161) {
            return;
        }
        int i10 = bArr[i2 + 3] & 255;
        if (i10 == 16) {
            if (this.f4888n == 1 && this.f4887m != (i4 = (bArr[i2 + 4] >> 2) & 1)) {
                this.f4887m = i4;
                if (i4 == 1) {
                    o1.x.C(pt.f9201f, 104, new int[]{1}, null, null);
                } else {
                    o1.x.C(pt.f9201f, 104, new int[]{0}, null, null);
                }
            }
            if (P == 1) {
                int i11 = (bArr[i2 + 4] >> 6) & 1;
                if (i11 == 1) {
                    if (!o1.u.S(a.b.Q)) {
                        this.f4892r = true;
                        o1.u.f(a.b.R);
                    }
                } else if (i11 == 0 && this.f4892r) {
                    if (o1.u.S(a.b.Q)) {
                        z.k.s(227, 0, 103, 3, 1, 0, 128);
                        l0.b0.l0(6, 0);
                        l0.b0.l0(6, 1);
                    }
                    this.f4892r = false;
                }
            }
            st.z0(103, (bArr[i2 + 4] >> 3) & 1);
            st.z0(116, (bArr[i2 + 5] >> 0) & 1);
            return;
        }
        if (i10 == 18) {
            int i12 = bArr[i2 + 4] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i12 >> 4) & 1);
                st.z0(1, (i12 >> 5) & 1);
                st.z0(4, (i12 >> 6) & 1);
                st.z0(3, (i12 >> 7) & 1);
            } else {
                st.z0(2, (i12 >> 5) & 1);
                st.z0(1, (i12 >> 4) & 1);
                st.z0(4, (i12 >> 7) & 1);
                st.z0(3, (i12 >> 6) & 1);
            }
            st.z0(5, (i12 >> 2) & 1);
            st.z0(0, (i12 >> 3) & 1);
            return;
        }
        if (i10 != 23) {
            if (i10 != 28) {
                if (i10 != 25) {
                    if (i10 != 26) {
                        return;
                    }
                    int i13 = i2 + 4;
                    st.z0(112, (bArr[i13] >> 7) & 1);
                    st.z0(113, (bArr[i13] >> 6) & 1);
                    st.z0(114, (bArr[i13] >> 5) & 1);
                    st.z0(115, (bArr[i13] >> 4) & 1);
                    return;
                }
                st.z0(105, (((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255)) & 65535);
                st.z0(106, (((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255)) & 65535);
                st.z0(107, (((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 10] & 255)) & 65535);
                st.z0(108, (((bArr[i2 + 11] << 8) & 65280) | (bArr[i2 + 12] & 255)) & 65535);
                st.z0(117, (((bArr[i2 + 13] << 8) & 65280) | (bArr[i2 + 14] & 255)) & 65535);
                int i14 = i2 + 15;
                st.z0(109, (bArr[i14] >> 0) & 1);
                st.z0(110, (bArr[i14] >> 1) & 1);
                st.z0(111, ((bArr[i2 + 18] & 255) | ((bArr[i2 + 16] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 17] << 8) & 65280)) & 16777215);
                return;
            }
            int i15 = i2 + 4;
            st.z0(10, (bArr[i15] >> 7) & 1);
            st.z0(11, (bArr[i15] >> 6) & 1);
            st.z0(12, (bArr[i15] >> 5) & 1);
            st.z0(65, (bArr[i15] >> 3) & 1);
            st.z0(16, (bArr[i15] >> 1) & 1);
            st.z0(14, (bArr[i15] >> 0) & 1);
            int i16 = i2 + 5;
            st.z0(18, (bArr[i16] >> 7) & 1);
            st.z0(19, (bArr[i16] >> 6) & 1);
            st.z0(20, (bArr[i16] >> 5) & 1);
            st.z0(49, (bArr[i16] >> 4) & 1);
            st.z0(22, (bArr[i16] >> 3) & 1);
            st.z0(23, (bArr[i16] >> 2) & 1);
            st.z0(24, (bArr[i16] >> 1) & 1);
            st.z0(50, (bArr[i16] >> 0) & 1);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                int i17 = i2 + 6;
                int i18 = bArr[i17] & 255;
                if (i18 == 0) {
                    st.z0(28, -2);
                } else if (i18 != 255) {
                    st.z0(28, bArr[i17] & 255);
                } else {
                    st.z0(28, -3);
                }
                int i19 = i2 + 7;
                int i20 = bArr[i19] & 255;
                if (i20 == 0) {
                    st.z0(27, -2);
                } else if (i20 != 255) {
                    st.z0(27, bArr[i19] & 255);
                } else {
                    st.z0(27, -3);
                }
            } else {
                int i21 = i2 + 6;
                int i22 = bArr[i21] & 255;
                if (i22 == 0) {
                    st.z0(27, -2);
                } else if (i22 != 255) {
                    st.z0(27, bArr[i21] & 255);
                } else {
                    st.z0(27, -3);
                }
                int i23 = i2 + 7;
                int i24 = bArr[i23] & 255;
                if (i24 == 0) {
                    st.z0(28, -2);
                } else if (i24 != 255) {
                    st.z0(28, bArr[i23] & 255);
                } else {
                    st.z0(28, -3);
                }
            }
            int i25 = i2 + 8;
            st.z0(21, (bArr[i25] >> 0) & 15);
            st.z0(49, (bArr[i25] >> 4) & 1);
            int i26 = i2 + 9;
            st.z0(29, (bArr[i26] >> 4) & 7);
            st.z0(30, (bArr[i26] >> 0) & 7);
            return;
        }
        byte b2 = bArr[i2 + 4];
        byte b3 = bArr[i2 + 5];
        this.f4877c = b2 & 255;
        int i27 = 0;
        while (true) {
            iArr = this.f4878d;
            if (i27 >= iArr.length) {
                break;
            }
            int i28 = this.f4877c;
            if (i28 == iArr[i27][0]) {
                if (i28 == 0) {
                    break;
                }
                this.f4876b = i27;
                break;
            }
            i27++;
        }
        int i29 = b3 & 255;
        if (i29 == 1) {
            if (i27 < iArr.length) {
                int i30 = this.f4877c;
                if (i30 != 14) {
                    if (i30 != 17) {
                        if (i30 != 20) {
                            switch (i30) {
                                case 8:
                                    break;
                                case 9:
                                case 10:
                                case 11:
                                    if (!o1.u.S(a.b.Q)) {
                                        o1.u.f(a.b.R);
                                    }
                                    break;
                                default:
                                    if (!o1.u.S(a.b.Q)) {
                                        l0.b0.l0(this.f4878d[i27][1], 0);
                                    }
                                    break;
                            }
                        }
                    } else if (P == 0) {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                    } else if (!o1.u.S(a.b.Q)) {
                        o1.u.f(a.b.R);
                    }
                } else if (!o1.u.S(a.b.Q)) {
                    l0.b0.l0(1, 0);
                    l0.b0.l0(1, 1);
                }
            }
            this.f4889o = false;
            return;
        }
        if (i29 != 2) {
            if (i29 == 0) {
                if (i27 < iArr.length && (i5 = this.f4877c) != 14 && i5 != 17 && i5 != 20) {
                    switch (i5) {
                        case 8:
                            if (!o1.u.S(a.b.Q)) {
                                l0.b0.l0(5, 0);
                                l0.b0.l0(5, 1);
                            }
                            break;
                        case 9:
                        case 10:
                        case 11:
                            break;
                        default:
                            if (!o1.u.S(a.b.Q)) {
                                l0.b0.l0(this.f4878d[this.f4876b][1], 1);
                            }
                            break;
                    }
                }
                this.f4889o = false;
                return;
            }
            return;
        }
        if (i27 >= iArr.length || this.f4889o) {
            return;
        }
        int i31 = this.f4877c;
        if (i31 != 8) {
            if (i31 != 14) {
                if (i31 == 20) {
                    if (o1.u.S(a.b.Q)) {
                        l0.b0.l0(13, 0);
                        l0.b0.l0(13, 1);
                        z.k.s(227, 0, 103, 3, 1, 0, 128);
                        this.f4896v = true;
                    } else {
                        l0.b0.l0(13, 0);
                        l0.b0.l0(13, 1);
                    }
                }
            } else if (o1.u.S(a.b.Q)) {
                l0.b0.l0(6, 0);
                l0.b0.l0(6, 1);
                l0.b0.l0(1, 0);
                l0.b0.l0(1, 1);
                z.k.s(227, 0, 103, 3, 1, 0, 128);
                this.f4896v = true;
            }
        } else if (!o1.u.S(a.b.Q)) {
            o1.u.f(a.b.R);
        } else if (o1.u.S(a.b.Q)) {
            z.k.s(227, 0, 103, 3, 1, 0, 128);
            l0.b0.l0(6, 0);
            l0.b0.l0(6, 1);
        }
        this.f4889o = true;
    }

    @Override // k0.nt
    public void W2() {
        o1.y yVar = u0.c.f17381m;
        yVar.d(this.G);
        l0.b0.p0(this.J);
        yVar.d(this.H);
        y0.g.f18105t.d(this.f4894t);
        u0.c.G.d(this.f4897w);
        u0.c.f17369a.d(this.f4898x);
        u0.c.f17382n.d(this.f4899y);
        e.e.f1662e.d(this.f4900z);
        h0.d.f2523a.d(this.D);
        u0.c.f17392x.d(this.E);
        this.f4885k.j();
        l0.b0.p0(this.I);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 129) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            if (i2 == 1) {
                if (iArr == null || iArr.length <= 0) {
                    return;
                }
                z.k.s(227, 0, 103, 3, 0, 0, 128);
                return;
            }
            if (i2 != 2) {
                if (i2 == 3 && iArr != null && iArr.length > 0) {
                    z.k.s(227, 0, 112, 2, iArr[0], iArr[1]);
                    return;
                }
                return;
            }
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[4] == 4) {
                z.k.s(227, 0, 103, 3, 1, 0, 128);
                return;
            } else {
                z.k.s(227, 0, 107, 6, 2, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                return;
            }
        }
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        if (iArr[0] == 22) {
            q3(iArr[1]);
            return;
        }
        if (iArr[0] == 23) {
            p3(iArr[1]);
            return;
        }
        if (iArr[0] == 160) {
            m3(iArr[1]);
            return;
        }
        if (iArr[0] == 161) {
            n3(iArr[1]);
            return;
        }
        if (iArr[0] == 162) {
            l3(iArr[1]);
            return;
        }
        if (iArr[0] == 163) {
            o3(iArr[1]);
        } else if (iArr[0] == 19) {
            z.k.s(227, 0, 106, 2, iArr[0], iArr[1]);
        } else {
            z.k.s(227, 0, 106, 2, iArr[0], iArr[1]);
        }
    }

    public final void a3(int i2) {
        if (i2 == 1) {
            z.k.s(227, 0, 106, 2, 8, 1);
        } else if (i2 != 2) {
            z.k.s(227, 0, 106, 2, 8, 0);
        } else {
            z.k.s(227, 0, 106, 2, 8, 2);
        }
    }

    public final void b3(boolean z2) {
        a.f.p().s("SoundChangeFlag " + this.A);
        a.f.p().s("SoundChangeTo " + z2);
        if (this.A == z2) {
            return;
        }
        this.A = z2;
        if (z2) {
            z.k.s(1, 0, 145);
        } else {
            z.k.s(1, 0, 144);
        }
    }

    public final void l3(int i2) {
        st.z0(125, i2);
        O = i2;
        z.k.s(227, 0, 112, 2, 9, i2);
        int iB = this.f4885k.b(5, 0);
        int i3 = O;
        if (iB != i3) {
            this.f4885k.g(5, i3);
        }
    }

    public final void m3(int i2) {
        st.z0(123, i2);
        M = i2;
        int iB = this.f4885k.b(3, 0);
        int i3 = M;
        if (iB != i3) {
            this.f4885k.g(3, i3);
        }
    }

    public final void n3(int i2) {
        st.z0(124, i2);
        N = i2;
        int iB = this.f4885k.b(4, 0);
        int i3 = N;
        if (iB != i3) {
            this.f4885k.g(4, i3);
        }
    }

    public final void o3(int i2) {
        st.z0(126, i2);
        P = i2;
        z.k.s(227, 0, 112, 2, 5, i2);
        int iB = this.f4885k.b(6, 0);
        int i3 = P;
        if (iB != i3) {
            this.f4885k.g(6, i3);
        }
    }

    public final void p3(int i2) {
        st.z0(101, i2);
        K = i2;
        z.k.s(227, 106, 2, 23, i2);
        int iB = this.f4885k.b(1, 0);
        int i3 = K;
        if (iB != i3) {
            this.f4885k.g(1, i3);
        }
    }

    public final void q3(int i2) {
        st.z0(102, i2);
        L = i2;
        z.k.s(227, 0, 106, 2, 22, i2);
        int iB = this.f4885k.b(2, 0);
        int i3 = L;
        if (iB != i3) {
            this.f4885k.g(2, i3);
        }
    }
}
