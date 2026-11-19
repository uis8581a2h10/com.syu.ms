package k0;

import android.os.SystemProperties;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class xp extends nt {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f12262q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f12263r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12265c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12266d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 12}, new int[]{7, 13}, new int[]{16, 63}, new int[]{17, 5}, new int[]{18, 25}, new int[]{19, 15}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12267e = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12268f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12269g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f12270h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f12271i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f12272j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f12273k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public o1.g0 f12274l = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f12275m = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12276n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f12277o = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f12278p = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xp xpVar = xp.this;
            byte b2 = (byte) (xpVar.f12270h + 1);
            xpVar.f12270h = b2;
            if (b2 == 20) {
                xpVar.f12268f = true;
                if (xpVar.f12265c == 6) {
                    l0.b0.l0(12, 0);
                    l0.b0.l0(12, 1);
                }
                l0.b0.o0(xp.this.f12271i);
                xp.this.f12270h = (byte) 0;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 201, 6, (byte) (time.year - 2018), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, time.second);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(xp.this.f12278p);
            xp.this.f12276n = 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xp xpVar = xp.this;
            int i2 = xpVar.f12276n - 1;
            xpVar.f12276n = i2;
            if (i2 <= 0) {
                l0.b0.p0(xpVar.f12278p);
                xp.this.f12276n = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                xp xpVar2 = xp.this;
                xpVar2.e3(xpVar2.f12274l.b(1, 0));
                xp xpVar3 = xp.this;
                xpVar3.f3(xpVar3.f12274l.b(2, 0));
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f12274l.a();
        u0.c.f17381m.a(this.f12277o, 1);
        st.A(this.f12275m);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 1;
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f12265c = b3 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f12266d;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f12265c;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f12264b = i7;
                    this.f12267e = i8;
                    break;
                }
                i7++;
            }
            int i9 = this.f12265c;
            if (i9 == 0) {
                if (this.f12267e != 6) {
                    if ((b4 & 255) == 0) {
                        int i10 = this.f12264b;
                        if (i10 < iArr.length && i10 != 255) {
                            l0.b0.l0(iArr[i10][1], 1);
                        }
                        this.f12264b = 255;
                    }
                } else if (!this.f12268f) {
                    l0.b0.l0(16, 0);
                    l0.b0.l0(16, 1);
                }
                l0.b0.o0(this.f12271i);
                this.f12268f = false;
                this.f12270h = (byte) 0;
                this.f12269g = 0;
                this.f12267e = 0;
            }
            if (i9 == 6) {
                if (this.f12269g != b4) {
                    this.f12269g = b4;
                    if (b4 == 1) {
                        this.f12268f = false;
                        this.f12270h = (byte) 0;
                        l0.b0.a(this.f12271i);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i9 == 3) {
                if (b4 == 1) {
                    int i11 = h0.c.E;
                    if (i11 == 3 || i11 == 4 || i11 == 5) {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                        return;
                    } else {
                        l0.b0.l0(4, 0);
                        l0.b0.l0(4, 1);
                        return;
                    }
                }
                return;
            }
            if (i9 == 4) {
                if (b4 == 1) {
                    if (h0.c.E != 4) {
                        l0.b0.l0(3, 0);
                        l0.b0.l0(3, 1);
                        return;
                    } else {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                        return;
                    }
                }
                return;
            }
            int i12 = b4 & 255;
            if (i12 == 1) {
                if (i7 < iArr.length) {
                    l0.b0.l0(iArr[i7][1], 0);
                    return;
                }
                return;
            } else {
                if (i12 == 0) {
                    int i13 = this.f12264b;
                    if (i13 < iArr.length && i13 != 255) {
                        l0.b0.l0(iArr[i13][1], 1);
                    }
                    this.f12264b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 65) {
            int i14 = i2 + 2;
            st.z0(112, (bArr[i14] >> 6) & 1);
            st.z0(113, (bArr[i14] >> 5) & 1);
            st.z0(114, (bArr[i14] >> 4) & 1);
            st.z0(115, (bArr[i14] >> 0) & 3);
            st.z0(116, bArr[i2 + 3] & 255);
            st.z0(117, bArr[i2 + 4] & 255);
            int i15 = i2 + 5;
            st.z0(118, (bArr[i15] >> 7) & 1);
            st.z0(119, (bArr[i15] >> 6) & 1);
            st.z0(120, (bArr[i15] >> 5) & 1);
            st.z0(121, (bArr[i15] >> 4) & 1);
            st.z0(122, (bArr[i15] >> 3) & 1);
            st.z0(123, (bArr[i15] >> 2) & 1);
            st.z0(124, (bArr[i15] >> 1) & 1);
            st.z0(125, (bArr[i15] >> 0) & 1);
            st.z0(127, (bArr[i2 + 7] >> 0) & 255);
            return;
        }
        if (b2 == 125) {
            if ((bArr[i2 + 2] & 255) != 1) {
                return;
            }
            int i16 = i2 + 3;
            l0.c0.a((bArr[i16] >> 3) & 1, (bArr[i16] >> 4) & 1, 0);
            o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i16] & 255}, null, null);
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 40) {
            byte b5 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b5 >> 7) & 1);
                st.z0(2, (b5 >> 6) & 1);
            } else {
                st.z0(1, (b5 >> 6) & 1);
                st.z0(2, (b5 >> 7) & 1);
            }
            st.z0(4, (b5 >> 5) & 1);
            st.z0(3, (b5 >> 4) & 1);
            st.z0(5, (b5 >> 3) & 1);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 3], bArr[i2 + 2], false, 5560);
            return;
        }
        if (b2 == 56) {
            st.z0(102, bArr[i2 + 2] & 255);
            st.z0(103, bArr[i2 + 3] & 255);
            st.z0(104, bArr[i2 + 4] & 255);
            st.z0(105, bArr[i2 + 5] & 255);
            st.z0(98, bArr[i2 + 6] & 255);
            st.z0(99, bArr[i2 + 7] & 255);
            st.z0(100, bArr[i2 + 8] & 255);
            st.z0(101, bArr[i2 + 9] & 255);
            return;
        }
        if (b2 == 57) {
            int i17 = i2 + 2;
            st.z0(106, (bArr[i17] >> 0) & 15);
            st.z0(107, (bArr[i17] >> 4) & 15);
            int i18 = i2 + 3;
            st.z0(108, (bArr[i18] >> 0) & 15);
            st.z0(109, (bArr[i18] >> 4) & 15);
            return;
        }
        switch (b2) {
            case 34:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
                break;
            case 35:
                if (pt.a()) {
                    int i19 = i2 + 2;
                    int i20 = bArr[i19] & 255;
                    int i21 = i2 + 3;
                    int i22 = bArr[i21] & 255;
                    int i23 = i2 + 4;
                    int i24 = bArr[i23] & 255;
                    int i25 = i2 + 5;
                    int i26 = bArr[i25] & 255;
                    if (i20 == 0 && i22 == 0 && i24 == 0 && i26 == 0) {
                        u0.d.C2(0);
                    } else if ((l0.c0.f13057g != i20 || l0.c0.f13058h != i22 || l0.c0.f13059i != i24 || l0.c0.f13060j != i26) && u0.b.f17342o == 0) {
                        u0.d.C2(1);
                        l0.c0.f13061k = 4;
                        l0.b0.b(l0.c0.f13062l);
                    }
                    l0.c0.f13057g = i20;
                    l0.c0.f13058h = i22;
                    l0.c0.f13059i = i24;
                    l0.c0.f13060j = i26;
                    u0.d.D2(l0.c0.E0(bArr[i19] & 255));
                    u0.d.E2(l0.c0.E0(bArr[i21] & 255));
                    u0.d.F2(l0.c0.E0(bArr[i23] & 255));
                    u0.d.G2(l0.c0.E0(bArr[i25] & 255));
                }
                break;
            case 36:
                int i27 = i2 + 2;
                st.z0(10, (bArr[i27] >> 7) & 1);
                st.z0(12, (bArr[i27] >> 5) & 1);
                st.z0(13, (bArr[i27] >> 3) & 1);
                st.z0(62, (bArr[i27] >> 2) & 1);
                st.z0(16, (bArr[i27] >> 1) & 1);
                st.z0(65, (bArr[i27] >> 0) & 1);
                int i28 = bArr[i2 + 3] & 255;
                if (i28 != 1) {
                    if (i28 == 2) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i28 == 3) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i28 != 4) {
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
                st.z0(21, bArr[i2 + 4] & 255);
                int i29 = i2 + 5;
                int i30 = bArr[i29] & 255;
                int i31 = i2 + 6;
                int i32 = bArr[i31] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i30 = bArr[i31] & 255;
                    i32 = bArr[i29] & 255;
                }
                if (i30 == 31) {
                    st.z0(27, -2);
                } else if (i30 == 32) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, bArr[i29] & 255);
                }
                if (i32 == 31) {
                    st.z0(28, -2);
                } else if (i32 == 32) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, bArr[i31] & 255);
                }
                st.z0(68, bArr[i2 + 8] & 255);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f12274l.j();
        u0.c.f17381m.d(this.f12277o);
        l0.b0.p0(this.f12278p);
        st.r0(this.f12275m);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 128) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 144, 1, iArr[0]);
            return;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, 168, 2, iArr[0], iArr[1]);
            return;
        }
        int i3 = iArr[0];
        if (i3 == 1) {
            e3(iArr[1]);
        } else if (i3 != 255) {
            z.k.s(227, 200, 2, iArr[0], iArr[1]);
        } else {
            f3(iArr[1]);
        }
    }

    public final void e3(int i2) {
        st.z0(111, i2);
        z.k.s(227, 200, 2, 1, i2);
        f12262q = i2;
        int iB = this.f12274l.b(1, 0);
        int i3 = f12262q;
        if (iB != i3) {
            this.f12274l.g(1, i3);
        }
    }

    public final void f3(int i2) {
        st.z0(126, i2);
        f12263r = i2;
        int iB = this.f12274l.b(2, 0);
        int i3 = f12263r;
        if (iB != i3) {
            this.f12274l.g(2, i3);
        }
    }
}
