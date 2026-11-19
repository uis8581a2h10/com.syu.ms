package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class a8 extends nt {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f3176s = 10;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f3177t = 10;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f3178u = 10;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f3179v = 7;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f3180w = 7;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f3181x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f3182y = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3184c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f3185d = {new int[]{16, 12}, new int[]{17, 2}, new int[]{18, 3}, new int[]{19, 4}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 18}, new int[]{23, 26}, new int[]{24, 0}, new int[]{25, 7}, new int[]{26, 8}, new int[]{27, 12}, new int[]{28, 5}, new int[]{29, 15}, new int[]{30, 38}, new int[]{31, 75}, new int[]{32, 4}, new int[]{33, 1}, new int[]{34, 16}, new int[]{35, 64}, new int[]{36, 3}, new int[]{37, 18}, new int[]{38, 19}, new int[]{39, 20}, new int[]{40, 13}, new int[]{41, 5}, new int[]{42, 74}, new int[]{43, 75}, new int[]{44, 55}, new int[]{45, 4}, new int[]{46, 74}, new int[]{47, 25}, new int[]{49, 1}, new int[]{50, 58}, new int[]{51, 18}, new int[]{52, 55}, new int[]{53, 18}, new int[]{54, 53}, new int[]{55, 22}, new int[]{56, 66}, new int[]{57, 65}, new int[]{58, 78}, new int[]{59, 64}, new int[]{60, 16}, new int[]{48, 13}, new int[]{132, 7}, new int[]{133, 8}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f3186e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f3187f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3188g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f3189h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f3190i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o1.g0 f3191j = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3192k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3193l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3194m = 5;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3195n = 6;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3196o = 7;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3197p = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3198q = 9;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f3199r = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.e0.c();
        }
    }

    public class b implements Runnable {
        public b() {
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

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(a8.this.f3190i);
            a8.this.f3188g = 7;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a8 a8Var = a8.this;
            int i2 = a8Var.f3188g - 1;
            a8Var.f3188g = i2;
            if (i2 <= 0) {
                l0.b0.p0(a8Var.f3190i);
                a8.this.f3188g = 7;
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
            a8 a8Var2 = a8.this;
            a8Var2.d3(a8Var2.f3191j.b(8, 0));
            if (pt.f9195c != 2) {
                return;
            }
            a8 a8Var3 = a8.this;
            a8Var3.b3(a8Var3.f3191j.b(3, 10), a8.this.f3191j.b(4, 10), a8.this.f3191j.b(5, 10));
            a8 a8Var4 = a8.this;
            a8Var4.a3(a8Var4.f3191j.b(6, 7), a8.this.f3191j.b(7, 7));
            a8 a8Var5 = a8.this;
            a8Var5.c3(a8Var5.f3191j.b(9, 10));
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 7, 6, (byte) time.minute, (byte) time.hour, DateFormat.is24HourFormat(App.c()) ? 1 : 0);
            int i2 = pt.f9195c;
            if (i2 == 0 || i2 == 2) {
                z.k.s(227, 7, 238, 32, 134, 0);
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void N2() {
        if (pt.f9195c != 2) {
            return;
        }
        y0.f.C0 = 36;
    }

    @Override // k0.nt
    public void S2() {
        this.f3191j.a();
        st.A(this.f3186e);
        w0.e.f17810a.a(this.f3186e, 1);
        st.A(this.f3199r);
        u0.c.f17381m.a(this.f3189h, 1);
        if (pt.f9195c != 2) {
            ot otVar = this.f8513a;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 0;
            otVar.f8829f = 0;
            otVar.f8830g = 0;
            otVar.f8825b = 0;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
            otVar.f8838o = 0;
            return;
        }
        ot otVar2 = this.f8513a;
        otVar2.f8824a = new String[]{"com.syu.canbus"};
        otVar2.f8828e = 0;
        otVar2.f8829f = 0;
        otVar2.f8830g = 0;
        otVar2.f8825b = 1;
        otVar2.f8826c = 0;
        otVar2.f8827d = 0;
        otVar2.f8838o = 0;
        if (pt.a()) {
            y0.g.f18089d.a(this.f3187f, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 != 2) {
            if (b2 == 4) {
                if (pt.a()) {
                    byte b3 = bArr[i2 + 2];
                    byte b4 = bArr[i2 + 3];
                    u0.d.R2(l0.e0.q(((b4 & 192) >> 6) & 255));
                    u0.d.S2(l0.e0.q(((b4 & 48) >> 4) & 255));
                    u0.d.T2(l0.e0.q(((b4 & DhcpPacket.DHCP_HOST_NAME) >> 2) & 255));
                    u0.d.U2(l0.e0.q(b4 & 3 & 255));
                    u0.d.D2(l0.e0.q(((b3 & 192) >> 6) & 255));
                    u0.d.E2(l0.e0.q(((b3 & 48) >> 4) & 255));
                    u0.d.F2(l0.e0.q(((b3 & DhcpPacket.DHCP_HOST_NAME) >> 2) & 255));
                    u0.d.G2(l0.e0.q(b3 & 3 & 255));
                    return;
                }
                return;
            }
            if (b2 != 125) {
                return;
            }
            int i4 = bArr[i2 + 2] & 255;
            if (i4 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i5 = i2 + 3;
                    l0.c0.b((bArr[i5] >> 3) & 1, (bArr[i5] >> 4) & 1, 0);
                    return;
                } else {
                    int i6 = i2 + 3;
                    l0.c0.a((bArr[i6] >> 3) & 1, (bArr[i6] >> 4) & 1, 0);
                    return;
                }
            }
            if (i4 == 3) {
                int i7 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i7);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i7}, null, null);
                return;
            } else if (i4 == 8) {
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                return;
            } else {
                if (i4 != 10) {
                    return;
                }
                st.z0(1032, (bArr[i2 + 3] & 255) | (65280 & (bArr[i2 + 4] << 8)));
                return;
            }
        }
        if (pt.a()) {
            int i8 = bArr[i2 + 2] & 255;
            this.f3184c = i8;
            int i9 = 0;
            while (true) {
                iArr = this.f3185d;
                if (i9 >= iArr.length) {
                    break;
                }
                int i10 = this.f3184c;
                if (i10 == iArr[i9][0]) {
                    if (i10 == 0) {
                        break;
                    }
                    this.f3183b = i9;
                    break;
                }
                i9++;
            }
            if (bArr[i2] == 5) {
                if (i8 != 0) {
                    if (i9 < iArr.length) {
                        l0.b0.l0(iArr[i9][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i11 = this.f3183b;
                    if (i11 < iArr.length && i11 != 255) {
                        l0.b0.l0(iArr[i11][1], 1);
                    }
                    this.f3183b = 255;
                    return;
                }
            }
            if (bArr[i2] == 6) {
                int i12 = bArr[i2 + 3] & 255;
                int i13 = this.f3184c;
                if (i13 != 25) {
                    if (i13 != 26) {
                        if (i13 == 38) {
                            for (int i14 = 0; i14 < (i12 & 255); i14++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                            return;
                        }
                        if (i13 == 39) {
                            for (int i15 = 0; i15 < (i12 & 255); i15++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                            return;
                        }
                        if (i13 != 132) {
                            if (i13 != 133) {
                                int i16 = i12 & 255;
                                if (i16 == 1) {
                                    if (i9 < iArr.length) {
                                        l0.b0.l0(iArr[i9][1], 0);
                                        return;
                                    }
                                    return;
                                } else {
                                    if (i16 == 0) {
                                        int i17 = this.f3183b;
                                        if (i17 < iArr.length && i17 != 255) {
                                            l0.b0.l0(iArr[i17][1], 1);
                                        }
                                        this.f3183b = 255;
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                    for (int i18 = 0; i18 < (i12 & 255); i18++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    return;
                }
                for (int i19 = 0; i19 < (i12 & 255); i19++) {
                    l0.b0.l0(7, 0);
                }
                l0.b0.l0(7, 1);
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f3191j.j();
        st.r0(this.f3186e);
        w0.e.f17810a.d(this.f3186e);
        st.r0(this.f3199r);
        y0.g.f18089d.d(this.f3187f);
        u0.c.f17381m.d(this.f3189h);
        l0.b0.p0(this.f3190i);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 113) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 2) {
            if (iArr != null) {
                b3(iArr[0], iArr[1], iArr[2]);
            }
        } else if (i2 == 3) {
            if (iArr != null) {
                a3(iArr[0], iArr[1]);
            }
        } else if (i2 == 5) {
            if (iArr != null) {
                c3(iArr[0]);
            }
        } else if (i2 == 8 && iArr != null) {
            d3(iArr[0]);
        }
    }

    public final void a3(int i2, int i3) {
        f3179v = i2;
        f3180w = i3;
        z.k.s(227, 6, 7, i2, i3);
        st.z0(102, f3180w);
        int iB = this.f3191j.b(7, 7);
        int i4 = f3180w;
        if (iB != i4) {
            this.f3191j.g(7, i4);
        }
        st.z0(101, f3179v);
        int iB2 = this.f3191j.b(6, 7);
        int i5 = f3179v;
        if (iB2 != i5) {
            this.f3191j.g(6, i5);
        }
    }

    public final void b3(int i2, int i3, int i4) {
        f3176s = i2;
        f3177t = i3;
        f3178u = i4;
        z.k.s(227, 7, 8, i2, i3, i4);
        st.z0(98, f3176s);
        int iB = this.f3191j.b(3, 10);
        int i5 = f3176s;
        if (iB != i5) {
            this.f3191j.g(3, i5);
        }
        st.z0(99, f3177t);
        int iB2 = this.f3191j.b(4, 10);
        int i6 = f3177t;
        if (iB2 != i6) {
            this.f3191j.g(4, i6);
        }
        st.z0(100, f3178u);
        int iB3 = this.f3191j.b(5, 10);
        int i7 = f3178u;
        if (iB3 != i7) {
            this.f3191j.g(5, i7);
        }
    }

    public final void c3(int i2) {
        f3182y = i2;
        z.k.s(227, 5, 5, i2);
        st.z0(112, f3182y);
        int iB = this.f3191j.b(9, 10);
        int i3 = f3182y;
        if (iB != i3) {
            this.f3191j.g(9, i3);
        }
    }

    public final void d3(int i2) {
        f3181x = i2;
        z.k.s(227, 6, 3, 1, i2);
        st.z0(111, f3181x);
        int iB = this.f3191j.b(8, 0);
        int i3 = f3181x;
        if (iB != i3) {
            this.f3191j.g(8, i3);
        }
    }
}
