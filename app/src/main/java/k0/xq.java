package k0;

import android.os.SystemProperties;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class xq extends nt {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f12283m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12285c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12286d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 12}, new int[]{6, 2}, new int[]{7, 18}, new int[]{8, 26}, new int[]{10, 0}, new int[]{20, 13}, new int[]{21, 21}, new int[]{22, 54}, new int[]{23, 5}, new int[]{24, 1}, new int[]{25, 25}, new int[]{26, 55}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12287e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12288f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f12289g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f12290h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o1.g0 f12291i = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f12292j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f12293k = new c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f12294l = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(xq.this.f12290h);
            xq.this.f12288f = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xq xqVar = xq.this;
            int i2 = xqVar.f12288f - 1;
            xqVar.f12288f = i2;
            if (i2 <= 0) {
                l0.b0.p0(xqVar.f12290h);
                xq.this.f12288f = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                xq xqVar2 = xq.this;
                xqVar2.c3(xqVar2.f12291i.b(1, 0));
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1) {
                st.z0(134, 1);
            } else {
                st.z0(134, 0);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 200, 3, time.hour, time.minute, time.second);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f12291i.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8831h = 0;
        otVar.f8832i = 1;
        u0.c.f17381m.a(this.f12289g, 1);
        st.A(this.f12294l);
        u0.c.f17374f.a(this.f12293k, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == -1) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        }
        if (b2 == 22) {
            st.z0(1031, ((bArr[i2 + 2] & 255) | ((bArr[i2 + 3] << 8) & 65280)) / 16);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, false, 6592);
            return;
        }
        if (b2 == 48) {
            if (pt.f9191a == 14418374) {
                int i7 = i2 + 2;
                if (this.f12287e != ((bArr[i7] >> 7) & 1)) {
                    int i8 = (bArr[i7] >> 7) & 1;
                    this.f12287e = i8;
                    if (i8 == 1) {
                        st.a(1);
                        return;
                    } else {
                        st.a(0);
                        return;
                    }
                }
                return;
            }
            int i9 = i2 + 2;
            if (this.f12287e != ((bArr[i9] >> 7) & 1)) {
                int i10 = (bArr[i9] >> 7) & 1;
                this.f12287e = i10;
                if (f12283m == 1) {
                    if (i10 == 1) {
                        if (o1.u.T(a.b.O)) {
                            return;
                        }
                        st.t();
                        return;
                    } else {
                        if (o1.u.T(a.b.O)) {
                            st.f();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (b2 == 50) {
            st.z0(131, bArr[i2 + 2] & 255);
            return;
        }
        if (b2 == 58) {
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 4) & 1);
                st.z0(2, (b3 >> 5) & 1);
            } else {
                st.z0(1, (b3 >> 5) & 1);
                st.z0(2, (b3 >> 4) & 1);
            }
            st.z0(3, (b3 >> 3) & 1);
            st.z0(4, (b3 >> 2) & 1);
            st.z0(5, (b3 >> 1) & 1);
            st.z0(0, (b3 >> 0) & 1);
            st.z0(98, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 4] & 255));
            int i11 = i2 + 5;
            st.z0(99, (bArr[i11] >> 7) & 1);
            st.z0(100, (bArr[i11] >> 6) & 1);
            return;
        }
        if (b2 == 102) {
            int i12 = i2 + 2;
            st.z0(101, (bArr[i12] >> 7) & 1);
            st.z0(102, (bArr[i12] >> 6) & 1);
            st.z0(103, (bArr[i12] >> 5) & 1);
            st.z0(104, (bArr[i12] >> 4) & 1);
            int i13 = i2 + 3;
            st.z0(105, (bArr[i13] >> 5) & 7);
            st.z0(106, (bArr[i13] >> 3) & 3);
            st.z0(107, (bArr[i13] >> 2) & 1);
            st.z0(108, (bArr[i13] >> 1) & 1);
            st.z0(109, (bArr[i2 + 4] >> 6) & 1);
            int i14 = i2 + 5;
            st.z0(110, (bArr[i14] >> 7) & 1);
            st.z0(111, (bArr[i14] >> 5) & 3);
            st.z0(112, (bArr[i14] >> 4) & 1);
            st.z0(113, (bArr[i14] >> 3) & 1);
            int i15 = i2 + 6;
            st.z0(114, (bArr[i15] >> 7) & 1);
            st.z0(115, (bArr[i15] >> 6) & 1);
            st.z0(116, (bArr[i15] >> 4) & 3);
            st.z0(117, (bArr[i15] >> 0) & 15);
            int i16 = i2 + 7;
            st.z0(118, (bArr[i16] >> 7) & 1);
            st.z0(119, (bArr[i16] >> 6) & 1);
            st.z0(120, (bArr[i16] >> 0) & 15);
            int i17 = i2 + 8;
            st.z0(121, (bArr[i17] >> 7) & 1);
            st.z0(122, (bArr[i17] >> 6) & 1);
            st.z0(123, (bArr[i17] >> 5) & 1);
            st.z0(124, (bArr[i17] >> 0) & 31);
            int i18 = i2 + 9;
            st.z0(125, (bArr[i18] >> 6) & 3);
            st.z0(126, (bArr[i18] >> 4) & 3);
            st.z0(127, (bArr[i18] >> 3) & 1);
            st.z0(128, (bArr[i18] >> 2) & 1);
            st.z0(129, (bArr[i18] >> 1) & 1);
            st.z0(130, (bArr[i18] >> 0) & 1);
            return;
        }
        if (b2 == 103) {
            int i19 = i2 + 2;
            l0.c0.N1((bArr[i19] >> 1) & 1, (bArr[i19] >> 0) & 1, 0);
            return;
        }
        switch (b2) {
            case 32:
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                this.f12285c = b4 & 255;
                int i20 = 0;
                while (true) {
                    iArr = this.f12286d;
                    if (i20 < iArr.length) {
                        int i21 = this.f12285c;
                        if (i21 != iArr[i20][0]) {
                            i20++;
                        } else if (i21 != 0) {
                            this.f12284b = i20;
                        }
                    }
                }
                int i22 = this.f12285c;
                if (i22 == 3) {
                    if ((b5 & 255) == 1) {
                        int i23 = h0.c.E;
                        if (i23 == 3 || i23 == 4 || i23 == 5) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        } else {
                            l0.b0.l0(3, 0);
                            l0.b0.l0(3, 1);
                        }
                    }
                } else if (i22 != 4) {
                    int i24 = b5 & 255;
                    if (i24 != 1) {
                        if (i24 == 0) {
                            int i25 = this.f12284b;
                            if (i25 < iArr.length && i25 != 255) {
                                l0.b0.l0(iArr[i25][1], 1);
                            }
                            this.f12284b = 255;
                        }
                    } else if (i20 < iArr.length) {
                        l0.b0.l0(iArr[i20][1], 0);
                    }
                } else if ((b5 & 255) == 1) {
                    if (h0.c.E == 4) {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                    } else {
                        l0.b0.l0(4, 0);
                        l0.b0.l0(4, 1);
                    }
                }
                break;
            case 33:
                int i26 = i2 + 2;
                st.z0(14, (bArr[i26] >> 7) & 1);
                st.z0(13, (bArr[i26] >> 4) & 1);
                st.z0(11, (bArr[i26] >> 3) & 1);
                st.z0(12, (bArr[i26] >> 2) & 1);
                st.z0(65, (bArr[i26] >> 1) & 1);
                st.z0(16, (bArr[i26] >> 0) & 1);
                st.z0(21, bArr[i2 + 3] & 255);
                int i27 = bArr[i2 + 4] & 255;
                if (i27 != 0) {
                    if (i27 == 1) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i27 == 2) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i27 == 3) {
                        i6 = 0;
                        i5 = 0;
                        i4 = 1;
                    } else if (i27 != 4) {
                        i4 = 0;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    }
                    i5 = i6;
                } else {
                    i4 = 0;
                    i5 = 0;
                    i6 = 1;
                }
                st.z0(18, i4);
                st.z0(19, i6);
                st.z0(20, i5);
                int i28 = i2 + 5;
                int i29 = bArr[i28] & 255;
                int i30 = i2 + 6;
                int i31 = bArr[i30] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i29 = bArr[i30] & 255;
                    i31 = bArr[i28] & 255;
                }
                if (i29 == 0) {
                    st.z0(27, -2);
                } else if (i29 == 255) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i29);
                }
                if (i31 == 0) {
                    st.z0(28, -2);
                } else if (i31 != 255) {
                    st.z0(28, i31);
                } else {
                    st.z0(28, -3);
                }
                break;
            case 34:
                u0.d.R2(l0.c0.s1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.s1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.s1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.s1(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i32 = i2 + 2;
                int i33 = bArr[i32] & 255;
                int i34 = i2 + 3;
                int i35 = bArr[i34] & 255;
                int i36 = i2 + 4;
                int i37 = bArr[i36] & 255;
                int i38 = i2 + 5;
                int i39 = bArr[i38] & 255;
                if (i33 == 0 && i35 == 0 && i37 == 0 && i39 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i33 || l0.c0.f13058h != i35 || l0.c0.f13059i != i37 || l0.c0.f13060j != i39) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i33;
                l0.c0.f13058h = i35;
                l0.c0.f13059i = i37;
                l0.c0.f13060j = i39;
                u0.d.D2(l0.c0.s1(bArr[i32] & 255));
                u0.d.E2(l0.c0.s1(bArr[i34] & 255));
                u0.d.F2(l0.c0.s1(bArr[i36] & 255));
                u0.d.G2(l0.c0.s1(bArr[i38] & 255));
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f12291i.j();
        u0.c.f17381m.d(this.f12289g);
        l0.b0.p0(this.f12290h);
        st.r0(this.f12294l);
        u0.c.f17374f.d(this.f12293k);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 136) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 224, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 136, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 133, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 3) {
            z.k.s(227, 167, 1, iArr[0]);
        } else if (i2 == 4 && iArr != null && iArr.length > 0) {
            c3(iArr[0]);
        }
    }

    public final void c3(int i2) {
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 1) {
            i2 = 1;
        }
        f12283m = i2;
        st.z0(135, i2);
        int iB = this.f12291i.b(1, 0);
        int i3 = f12283m;
        if (iB != i3) {
            this.f12291i.g(1, i3);
        }
    }
}
