package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class s3 extends nt {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f10065s = 10;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f10066t = 10;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f10067u = 10;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f10068v = 7;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f10069w = 7;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10071c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f10072d = {new int[]{16, 29}, new int[]{17, 2}, new int[]{18, 3}, new int[]{19, 4}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 18}, new int[]{23, 26}, new int[]{24, 0}, new int[]{25, 7}, new int[]{26, 8}, new int[]{27, 21}, new int[]{28, 54}, new int[]{29, 18}, new int[]{30, 38}, new int[]{31, 3}, new int[]{32, 4}, new int[]{33, 1}, new int[]{34, 16}, new int[]{35, 64}, new int[]{36, 5}, new int[]{37, 29}, new int[]{38, 19}, new int[]{39, 20}, new int[]{40, 13}, new int[]{41, 5}, new int[]{42, 74}, new int[]{43, 75}, new int[]{44, 55}, new int[]{45, 9}, new int[]{46, 6}, new int[]{47, 34}, new int[]{49, 1}, new int[]{50, 58}, new int[]{51, 18}, new int[]{52, 35}, new int[]{53, 18}, new int[]{54, 53}, new int[]{55, 22}, new int[]{56, 66}, new int[]{57, 65}, new int[]{58, 78}, new int[]{59, 64}, new int[]{60, 16}, new int[]{48, 13}, new int[]{132, 7}, new int[]{133, 8}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f10073e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10074f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f10075g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f10076h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o1.g0 f10077i = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f10078j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10079k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f10080l = 5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10081m = 6;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f10082n = 7;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f10083o = new d();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f10084p = new e();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public byte f10085q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f10086r = new f();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = y0.f.f18032c;
            if (i2 <= 35) {
                z.k.s(227, 5, 5, i2);
            } else {
                z.k.s(227, 5, 5, 35);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(s3.this.f10076h);
            s3.this.f10074f = 7;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s3 s3Var = s3.this;
            int i2 = s3Var.f10074f - 1;
            s3Var.f10074f = i2;
            if (i2 <= 0) {
                l0.b0.p0(s3Var.f10076h);
                s3.this.f10074f = 7;
                return;
            }
            int i3 = u0.b.f17301a0;
            if (i3 != 1) {
                if (i3 == 0) {
                    z.k.s(227, 5, 4, 1);
                    return;
                }
                return;
            }
            z.k.s(227, 5, 4, 0);
            z.k.s(227, 5, 255, 127);
            int i4 = pt.f9195c;
            if (i4 == 2 || i4 == 3) {
                s3 s3Var2 = s3.this;
                s3Var2.b3(s3Var2.f10077i.b(3, 10), s3.this.f10077i.b(4, 10), s3.this.f10077i.b(5, 10));
                s3 s3Var3 = s3.this;
                s3Var3.a3(s3Var3.f10077i.b(6, 7), s3.this.f10077i.b(7, 7));
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.e0.c();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.e0.k();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s3 s3Var = s3.this;
            byte b2 = (byte) (s3Var.f10085q + 1);
            s3Var.f10085q = b2;
            if (b2 > 5) {
                l0.b0.o0(s3Var.f10086r);
                s3.this.f10085q = (byte) 0;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void N2() {
        int i2 = pt.f9195c;
        if (i2 == 2 || i2 == 3) {
            y0.f.C0 = 36;
        }
    }

    @Override // k0.nt
    public void S2() {
        this.f10077i.a();
        if (pt.a()) {
            l0.b0.b(this.f10083o);
            y0.g.f18089d.a(this.f10084p, 1);
            y0.g.f18090e.a(this.f10084p, 1);
            w0.e.f17810a.a(this.f10083o, 1);
            u0.c.f17369a.a(this.f10083o, 1);
            u0.c.f17388t.a(this.f10083o, 1);
            u0.c.f17387s.a(this.f10083o, 1);
        }
        int i2 = pt.f9195c;
        if (i2 == 2) {
            ot otVar = this.f8513a;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 0;
            otVar.f8829f = 1;
            otVar.f8830g = 1;
            otVar.f8825b = 1;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
            if (pt.a()) {
                y0.g.f18089d.a(this.f10073e, 1);
                return;
            }
            return;
        }
        if (i2 != 3) {
            ot otVar2 = this.f8513a;
            otVar2.f8824a = null;
            otVar2.f8828e = 0;
            otVar2.f8829f = 1;
            otVar2.f8830g = 1;
            otVar2.f8825b = 0;
            otVar2.f8826c = 0;
            otVar2.f8827d = 0;
            return;
        }
        ot otVar3 = this.f8513a;
        otVar3.f8824a = new String[]{"com.syu.canbus"};
        otVar3.f8828e = 0;
        otVar3.f8829f = 0;
        otVar3.f8830g = 1;
        otVar3.f8825b = 0;
        otVar3.f8826c = 0;
        otVar3.f8827d = 0;
        if (pt.a()) {
            y0.g.f18089d.a(this.f10073e, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == 1) {
            if (bArr[i2] < 6) {
                int i4 = i2 + 2;
                int i5 = bArr[i4] & 128;
                int i6 = bArr[i4] & 127;
                u0.d.A3(i5 != 0 ? 1000 - (i6 * 10) : (i6 * 10) + 1000);
                return;
            }
            int i7 = i2 + 2;
            if ((bArr[i7] & 255) != 255) {
                int i8 = bArr[i7] & 128;
                int i9 = bArr[i7] & 127;
                u0.d.A3(i8 != 0 ? 1000 - (i9 * 10) : (i9 * 10) + 1000);
                return;
            } else {
                int i10 = i2 + 3;
                if ((bArr[i10] & 255) != 255) {
                    u0.d.B3(((((bArr[i10] & 255) * 10) + 1000) | 268435456) & (-1));
                    return;
                } else {
                    u0.d.A3(0);
                    return;
                }
            }
        }
        if (b2 != 2) {
            if (b2 == 3) {
                int i11 = i2 + 2;
                int i12 = bArr[i11] & 255;
                int i13 = i2 + 3;
                int i14 = bArr[i13] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i12 = bArr[i13] & 255;
                    i14 = bArr[i11] & 255;
                }
                st.z0(37, (i12 < 50 || i12 > 100) ? 0 : 1);
                if (i12 == 0) {
                    st.z0(27, -2);
                } else if (i12 == 30) {
                    st.z0(27, -3);
                } else if (i12 != 255) {
                    st.z0(27, (i12 * 5) + 170);
                } else {
                    st.z0(27, -1);
                }
                if (i14 == 0) {
                    st.z0(28, -2);
                } else if (i14 == 30) {
                    st.z0(28, -3);
                } else if (i14 != 255) {
                    st.z0(28, (i14 * 5) + 170);
                } else {
                    st.z0(28, -1);
                }
                int i15 = bArr[i2 + 4] & 255;
                st.z0(21, i15 <= 8 ? i15 : 8);
                byte b3 = bArr[i2 + 5];
                int[] iArr2 = new int[1];
                iArr2[0] = (b3 & 128) == 0 ? 0 : 1;
                st.z0(12, iArr2);
                st.z0(65, (b3 >> 6) & 1);
                st.z0(16, (b3 >> 5) & 1);
                st.z0(20, (b3 >> 4) & 1);
                st.z0(19, (b3 >> 3) & 1);
                st.z0(13, (b3 >> 2) & 1);
                st.z0(14, (b3 >> 1) & 1);
                st.z0(11, (b3 >> 0) & 1);
                return;
            }
            if (b2 == 4) {
                if (pt.a()) {
                    byte b4 = bArr[i2 + 2];
                    byte b5 = bArr[i2 + 3];
                    u0.d.R2(l0.e0.n(((b5 & 192) >> 6) & 255, 1));
                    int i16 = ((b5 & DhcpPacket.DHCP_HOST_NAME) >> 2) & 255;
                    u0.d.S2(l0.e0.n(i16, 2));
                    u0.d.T2(l0.e0.n(i16, 2));
                    u0.d.U2(l0.e0.n(b5 & 3 & 255, 1));
                    u0.d.D2(l0.e0.n(((b4 & 192) >> 6) & 255, 1));
                    int i17 = ((b4 & DhcpPacket.DHCP_HOST_NAME) >> 2) & 255;
                    u0.d.E2(l0.e0.n(i17, 2));
                    u0.d.F2(l0.e0.n(i17, 2));
                    u0.d.G2(l0.e0.n(b4 & 3 & 255, 1));
                    return;
                }
                return;
            }
            if (b2 != 5) {
                if (b2 == 8) {
                    if (pt.f9191a == 196745) {
                        l0.f0.f(bArr[i2 + 2]);
                        return;
                    }
                    return;
                } else {
                    if (b2 == 127 && pt.f9191a == 196745) {
                        st.M(new String(bArr, i2 + 2, i3 - 2));
                        return;
                    }
                    return;
                }
            }
            byte b6 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b6 >> 1) & 1);
                st.z0(2, (b6 >> 0) & 1);
            } else {
                st.z0(1, (b6 >> 0) & 1);
                st.z0(2, (b6 >> 1) & 1);
            }
            st.z0(4, (b6 >> 3) & 1);
            st.z0(3, (b6 >> 2) & 1);
            st.z0(5, (b6 >> 4) & 1);
            st.z0(0, (b6 >> 5) & 1);
            return;
        }
        if (pt.a()) {
            int i18 = bArr[i2 + 2] & 255;
            this.f10071c = i18;
            int i19 = 0;
            while (true) {
                iArr = this.f10072d;
                if (i19 >= iArr.length) {
                    break;
                }
                int i20 = this.f10071c;
                if (i20 == iArr[i19][0]) {
                    if (i20 == 0) {
                        break;
                    }
                    this.f10070b = i19;
                    break;
                }
                i19++;
            }
            if (bArr[i2] == 5) {
                if (i18 == 0) {
                    l0.b0.o0(this.f10086r);
                    this.f10085q = (byte) 0;
                    return;
                }
                int i21 = this.f10070b;
                if (i21 < iArr.length && i21 != 255 && this.f10085q == 0) {
                    l0.b0.l0(iArr[i21][1], 0);
                    l0.b0.l0(this.f10072d[this.f10070b][1], 1);
                    this.f10085q = (byte) (this.f10085q + 1);
                    l0.b0.a(this.f10086r);
                }
                this.f10070b = 255;
                return;
            }
            if (bArr[i2] == 6) {
                int i22 = bArr[i2 + 3] & 255;
                int i23 = this.f10071c;
                if (i23 != 25) {
                    if (i23 != 26) {
                        if (i23 == 38) {
                            for (int i24 = 0; i24 < (i22 & 255); i24++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                            return;
                        }
                        if (i23 == 39) {
                            for (int i25 = 0; i25 < (i22 & 255); i25++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                            return;
                        }
                        if (i23 != 132) {
                            if (i23 != 133) {
                                int i26 = i22 & 255;
                                if (i26 == 1) {
                                    if (i19 < iArr.length) {
                                        l0.b0.l0(iArr[i19][1], 0);
                                        return;
                                    }
                                    return;
                                } else {
                                    if (i26 == 0) {
                                        int i27 = this.f10070b;
                                        if (i27 < iArr.length && i27 != 255) {
                                            l0.b0.l0(iArr[i27][1], 1);
                                        }
                                        this.f10070b = 255;
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                    for (int i28 = 0; i28 < (i22 & 255); i28++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    return;
                }
                for (int i29 = 0; i29 < (i22 & 255); i29++) {
                    l0.b0.l0(7, 0);
                }
                l0.b0.l0(7, 1);
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f10077i.j();
        l0.b0.p0(this.f10083o);
        o1.y yVar = y0.g.f18089d;
        yVar.d(this.f10084p);
        y0.g.f18090e.d(this.f10084p);
        w0.e.f17810a.d(this.f10083o);
        u0.c.f17369a.d(this.f10083o);
        u0.c.f17388t.d(this.f10083o);
        u0.c.f17387s.d(this.f10083o);
        yVar.d(this.f10073e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 103) {
            return;
        }
        y.e.a(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 2) {
            if (iArr != null) {
                b3(iArr[0], iArr[1], iArr[2]);
            }
        } else if (i2 == 3 && iArr != null) {
            a3(iArr[0], iArr[1]);
        }
    }

    public final void a3(int i2, int i3) {
        f10068v = i2;
        f10069w = i3;
        z.k.s(227, 6, 7, i2, i3);
        st.z0(102, f10069w);
        int iB = this.f10077i.b(7, 7);
        int i4 = f10069w;
        if (iB != i4) {
            this.f10077i.g(7, i4);
        }
        st.z0(101, f10068v);
        int iB2 = this.f10077i.b(6, 7);
        int i5 = f10068v;
        if (iB2 != i5) {
            this.f10077i.g(6, i5);
        }
    }

    public final void b3(int i2, int i3, int i4) {
        f10065s = i2;
        f10066t = i3;
        f10067u = i4;
        z.k.s(227, 7, 8, i2, i3, i4);
        st.z0(98, f10065s);
        int iB = this.f10077i.b(3, 10);
        int i5 = f10065s;
        if (iB != i5) {
            this.f10077i.g(3, i5);
        }
        st.z0(99, f10066t);
        int iB2 = this.f10077i.b(4, 10);
        int i6 = f10066t;
        if (iB2 != i6) {
            this.f10077i.g(4, i6);
        }
        st.z0(100, f10067u);
        int iB3 = this.f10077i.b(5, 10);
        int i7 = f10067u;
        if (iB3 != i7) {
            this.f10077i.g(5, i7);
        }
    }
}
