package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class yf extends nt {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f12498o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f12499p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f12500q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12502c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12503d = {new int[]{0, -1}, new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 25}, new int[]{6, 29}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{16, 26}, new int[]{17, 12}, new int[]{18, 9}, new int[]{19, 38}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12504e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f12505f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f12506g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o1.g0 f12507h = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f12508i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12509j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f12510k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte f12511l = 5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12512m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f12513n = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yf yfVar = yf.this;
            byte b2 = (byte) (yfVar.f12505f + 1);
            yfVar.f12505f = b2;
            if (b2 > 11) {
                if (yf.f12498o == 1 && u0.b.f17352r0 == 0 && !o1.u.S(a.b.Q)) {
                    o1.u.c();
                }
                l0.b0.o0(yf.this.f12506g);
                yf.this.f12505f = (byte) 0;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yf yfVar = yf.this;
            int i2 = yfVar.f12509j;
            int i3 = y0.f.Q0;
            if (i2 != i3) {
                yfVar.f12509j = i3;
                if (u0.b.D == 13) {
                    z.k.s(227, 202, 8, 1, y0.f.Q0, 0, 0, 0, 0, 0, 0);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.D;
            int i3 = yf.this.f12512m;
            if (i2 != i3) {
                if (i3 == 13) {
                    z.k.s(227, 202, 8, 0, 0, 0, 0, 0, 0, 0, 0);
                }
                if (u0.b.D == 13) {
                    z.k.s(227, 202, 8, 1, 0, 0, 0, 0, 0, 0, 0);
                }
                yf.this.f12512m = u0.b.D;
            }
        }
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
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8835l = 1;
        otVar.f8838o = 1;
        this.f12507h.a();
        b3(this.f12507h.b(1, 1));
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        u0.c.f17369a.a(this.f12513n, 1);
        y0.g.f18105t.a(this.f12510k, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 22) {
            st.z0(1032, (bArr[i2 + 4] | ((bArr[i2 + 5] << 8) & 65280)) & 65535);
        }
        if (b2 == 38) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], true, 4800);
            return;
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f12502c = b3 & 255;
                int i4 = 0;
                while (true) {
                    iArr = this.f12503d;
                    if (i4 < iArr.length) {
                        int i5 = this.f12502c;
                        if (i5 != iArr[i4][0]) {
                            i4++;
                        } else if (i5 != 0) {
                            this.f12501b = i4;
                        }
                    }
                }
                if (this.f12502c != 16) {
                    int i6 = b4 & 255;
                    if (i6 != 1) {
                        if (i6 == 0) {
                            int i7 = this.f12501b;
                            if (i7 < iArr.length && i7 != 255) {
                                l0.b0.l0(iArr[i7][1], 1);
                            }
                            this.f12501b = 255;
                        }
                    } else if (i4 < iArr.length) {
                        l0.b0.l0(iArr[i4][1], 0);
                    }
                } else if ((b4 & 255) == 1) {
                    int i8 = h0.c.E;
                    if (i8 == 3 || i8 == 4 || i8 == 5) {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    } else if (!u0.i.l3().r3()) {
                        l0.b0.l0(6, 0);
                        l0.b0.l0(6, 1);
                    } else {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    }
                }
                break;
            case 33:
                byte b5 = bArr[i2 + 2];
                st.z0(10, (b5 >> 7) & 1);
                st.z0(11, (b5 >> 6) & 1);
                st.z0(12, (b5 >> 5) & 1);
                st.z0(13, (b5 >> 3) & 1);
                st.z0(14, (b5 >> 2) & 1);
                st.z0(15, (b5 >> 1) & 1);
                st.z0(16, (b5 >> 0) & 1);
                byte b6 = bArr[i2 + 3];
                st.z0(18, (b6 >> 7) & 1);
                st.z0(19, (b6 >> 6) & 1);
                st.z0(20, (b6 >> 5) & 1);
                int i9 = b6 & DhcpPacket.DHCP_DOMAIN_NAME;
                if (i9 > 7) {
                    i9 = 7;
                }
                st.z0(21, i9);
                int i10 = i2 + 4;
                byte b7 = bArr[i10];
                int i11 = i2 + 5;
                byte b8 = bArr[i11];
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    b7 = bArr[i11];
                    b8 = bArr[i10];
                }
                if (b7 == 0) {
                    st.z0(27, -2);
                } else if (b7 == 31) {
                    st.z0(27, -3);
                } else if (b7 < 1 || b7 > 29) {
                    st.z0(27, -1);
                } else {
                    st.z0(27, (b7 * 5) + 175);
                }
                if (b8 == 0) {
                    st.z0(28, -2);
                } else if (b8 == 31) {
                    st.z0(28, -3);
                } else if (b8 < 1 || b8 > 29) {
                    st.z0(28, -1);
                } else {
                    st.z0(28, (b8 * 5) + 175);
                }
                st.z0(33, (bArr[i2 + 6] >> 0) & 1);
                break;
            case 34:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
                break;
            case 35:
                if (pt.a()) {
                    int i12 = i2 + 2;
                    int i13 = bArr[i12] & 255;
                    int i14 = i2 + 3;
                    int i15 = bArr[i14] & 255;
                    int i16 = i2 + 4;
                    int i17 = bArr[i16] & 255;
                    int i18 = i2 + 5;
                    int i19 = bArr[i18] & 255;
                    if (u0.b.f17342o == 0) {
                        if (l0.c0.f13057g != i13 || l0.c0.f13058h != i15 || l0.c0.f13059i != i17 || l0.c0.f13060j != i19) {
                            if (i13 != 0 || i15 != 0 || i17 != 0 || i19 != 0) {
                                u0.d.C2(1);
                            } else if (u0.b.f17345p == 1) {
                                l0.c0.f13061k = 2;
                                l0.b0.b(l0.c0.f13062l);
                            }
                        }
                        l0.c0.f13057g = i13;
                        l0.c0.f13058h = i15;
                        l0.c0.f13059i = i17;
                        l0.c0.f13060j = i19;
                    }
                    u0.d.D2(l0.c0.E0(bArr[i12] & 255));
                    u0.d.E2(l0.c0.E0(bArr[i14] & 255));
                    u0.d.F2(l0.c0.E0(bArr[i16] & 255));
                    u0.d.G2(l0.c0.E0(bArr[i18] & 255));
                }
                break;
            case 36:
                byte b9 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b9 >> 7) & 1);
                    st.z0(2, (b9 >> 6) & 1);
                } else {
                    st.z0(1, (b9 >> 6) & 1);
                    st.z0(2, (b9 >> 7) & 1);
                }
                st.z0(3, (b9 >> 4) & 1);
                st.z0(4, (b9 >> 5) & 1);
                st.z0(5, (b9 >> 3) & 1);
                st.z0(0, (b9 >> 2) & 1);
                int i20 = (bArr[i2 + 3] >> 0) & 1;
                if (f12498o != i20) {
                    f12498o = i20;
                    if (u0.b.f17352r0 == 0) {
                        if (this.f12505f == 0 && f12498o == 1) {
                            l0.b0.a(this.f12506g);
                            this.f12505f = (byte) (this.f12505f + 1);
                        } else if (f12498o == 0) {
                            this.f12505f = (byte) 0;
                            l0.b0.o0(this.f12506g);
                            if (o1.u.S(a.b.Q)) {
                                o1.u.c();
                            }
                        }
                    }
                }
                int i21 = (bArr[i2 + 4] >> 6) & 3;
                if (f12499p != i21) {
                    f12499p = i21;
                    if (f12500q == 1) {
                        if (i21 == 2) {
                            if (!o1.u.S(a.b.Q)) {
                                this.f12504e = true;
                                st.t();
                                z.k.s(227, 202, 8, 1, 0, 0, 0, 0, 0, 0, 0);
                            } else {
                                this.f12504e = false;
                            }
                            break;
                        } else if (this.f12504e && o1.u.S(a.b.Q)) {
                            st.f();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f12507h.j();
        u0.c.f17381m.d(l0.c0.f13064n);
        u0.c.f17369a.d(this.f12513n);
        y0.g.f18105t.d(this.f12510k);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 99) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 202, 8, 1, 0, 0, 0, 0, 0, 0, 0);
        } else if (i2 == 1) {
            b3(iArr[0]);
        } else {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, 135, 2, iArr[0], iArr[1]);
        }
    }

    public final void b3(int i2) {
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 1) {
            i2 = 1;
        }
        f12500q = i2;
        st.z0(98, i2);
        int iB = this.f12507h.b(1, 0);
        int i3 = f12500q;
        if (iB != i3) {
            this.f12507h.g(1, i3);
        }
    }
}
