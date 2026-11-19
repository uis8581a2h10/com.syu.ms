package k0;

import android.net.dhcp.DhcpPacket;
import android.opengl.GLES10;
import android.os.Process;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class eq extends nt {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f4962l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4964c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4965d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{23, 5}, new int[]{48, 12}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4966e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f4967f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4968g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f4969h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f4970i = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o1.g0 f4971j = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4972k = 1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 137, 6, time.hour, time.minute, !DateFormat.is24HourFormat(App.c()) ? 1 : 0, time.year - 1999, time.month + 1, time.monthDay);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(eq.this.f4970i);
            eq.this.f4968g = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            eq eqVar = eq.this;
            int i2 = eqVar.f4968g - 1;
            eqVar.f4968g = i2;
            if (i2 <= 0) {
                l0.b0.p0(eqVar.f4970i);
                eq.this.f4968g = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                eq eqVar2 = eq.this;
                eqVar2.c3(eqVar2.f4971j.b(1, 0));
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f4971j.a();
        u0.c.f17381m.a(this.f4969h, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8835l = 0;
        st.A(this.f4967f);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 41) {
            if (this.f4966e) {
                return;
            }
            st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, true, GLES10.GL_AMBIENT);
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 51) {
            byte b3 = bArr[i2 + 2];
            if (b3 == 1) {
                st.z0(98, bArr[i2 + 3] & 255);
                st.z0(99, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                st.z0(100, ((bArr[i2 + 13] << 8) & 65280) | (bArr[i2 + 14] & 255));
                int i4 = i2 + 15;
                st.z0(101, (bArr[i4] >> 7) & 1);
                st.z0(102, (bArr[i4] >> 6) & 1);
                st.z0(103, (bArr[i4] >> 4) & 3);
                st.z0(104, (bArr[i4] >> 2) & 3);
                st.z0(105, (bArr[i4] >> 0) & 3);
                st.z0(106, bArr[i2 + 16] & 255);
                return;
            }
            if (b3 == 2) {
                st.z0(107, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 4] & 255));
                st.z0(108, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255));
                st.z0(109, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
                st.z0(110, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 10] & 255));
                st.z0(111, (bArr[i2 + 12] & 255) | ((bArr[i2 + 11] << 8) & 65280));
                return;
            }
            if (b3 != 3) {
                return;
            }
            st.z0(112, bArr[i2 + 3] & 255);
            st.z0(113, bArr[i2 + 4] & 255);
            st.z0(114, bArr[i2 + 5] & 255);
            st.z0(115, bArr[i2 + 6] & 255);
            st.z0(116, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
            st.z0(117, bArr[i2 + 9] & 255);
            st.z0(118, bArr[i2 + 10] & 255);
            st.z0(119, bArr[i2 + 11] & 255);
            st.z0(120, bArr[i2 + 12] & 255);
            st.z0(121, ((bArr[i2 + 13] << 8) & 65280) | (bArr[i2 + 14] & 255));
            st.z0(122, bArr[i2 + 15] & 255);
            st.z0(123, bArr[i2 + 16] & 255);
            st.z0(124, bArr[i2 + 17] & 255);
            st.z0(125, bArr[i2 + 18] & 255);
            st.z0(126, ((bArr[i2 + 19] << 8) & 65280) | (bArr[i2 + 20] & 255));
            st.z0(127, bArr[i2 + 21] & 255);
            st.z0(128, bArr[i2 + 22] & 255);
            st.z0(129, bArr[i2 + 23] & 255);
            st.z0(130, bArr[i2 + 24] & 255);
            st.z0(131, ((bArr[i2 + 25] << 8) & 65280) | (bArr[i2 + 26] & 255));
            st.z0(132, bArr[i2 + 27] & 255);
            st.z0(133, bArr[i2 + 28] & 255);
            st.z0(134, bArr[i2 + 29] & 255);
            st.z0(135, bArr[i2 + 30] & 255);
            st.z0(136, (bArr[i2 + 32] & 255) | ((bArr[i2 + 31] << 8) & 65280));
            return;
        }
        if (b2 == 125) {
            int i5 = bArr[i2 + 2] & 255;
            if (i5 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i6 = i2 + 3;
                    l0.c0.b((bArr[i6] >> 3) & 1, (bArr[i6] >> 4) & 1, 0);
                    return;
                } else {
                    int i7 = i2 + 3;
                    l0.c0.a((bArr[i7] >> 3) & 1, (bArr[i7] >> 4) & 1, 0);
                    return;
                }
            }
            if (i5 == 3) {
                int i8 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i8);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i8}, null, null);
                return;
            } else {
                if (i5 != 8) {
                    return;
                }
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f4966e = true;
                return;
            }
        }
        switch (b2) {
            case 32:
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                this.f4964c = b4 & 255;
                int i9 = 0;
                while (true) {
                    iArr = this.f4965d;
                    if (i9 < iArr.length) {
                        int i10 = this.f4964c;
                        if (i10 != iArr[i9][0]) {
                            i9++;
                        } else if (i10 != 0) {
                            this.f4963b = i9;
                        }
                    }
                }
                int i11 = b5 & 255;
                if (i11 != 1) {
                    if (i11 == 0) {
                        int i12 = this.f4963b;
                        if (i12 < iArr.length && i12 != 255) {
                            l0.b0.l0(iArr[i12][1], 1);
                        }
                        this.f4963b = 255;
                    }
                } else if (i9 < iArr.length) {
                    l0.b0.l0(iArr[i9][1], 0);
                }
                break;
            case 33:
                int i13 = i2 + 2;
                st.z0(10, (bArr[i13] >> 7) & 1);
                st.z0(11, (bArr[i13] >> 6) & 1);
                st.z0(12, (bArr[i13] >> 5) & 1);
                st.z0(62, (bArr[i13] >> 4) & 1);
                st.z0(13, (bArr[i13] >> 3) & 1);
                st.z0(16, (bArr[i13] >> 1) & 1);
                st.z0(38, (bArr[i13] >> 0) & 1);
                int i14 = i2 + 3;
                st.z0(18, (bArr[i14] >> 7) & 1);
                st.z0(19, (bArr[i14] >> 6) & 1);
                st.z0(20, (bArr[i14] >> 5) & 1);
                st.z0(21, bArr[i14] & DhcpPacket.DHCP_DOMAIN_NAME);
                int i15 = i2 + 6;
                st.z0(37, bArr[i15] & 1);
                int i16 = i2 + 4;
                int i17 = bArr[i16] & 255;
                int i18 = i2 + 5;
                int i19 = bArr[i18] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i17 = bArr[i18] & 255;
                    i19 = bArr[i16] & 255;
                }
                if (i17 == 0) {
                    st.z0(27, -2);
                } else if (i17 == 255) {
                    st.z0(27, -3);
                } else if (pt.f9203g[37] == 1) {
                    st.z0(27, i17 * 10);
                } else {
                    st.z0(27, i17 * 5);
                }
                if (i19 == 0) {
                    st.z0(28, -2);
                } else if (i19 == 255) {
                    st.z0(28, -3);
                } else if (pt.f9203g[37] == 1) {
                    st.z0(28, i19 * 10);
                } else {
                    st.z0(28, i19 * 5);
                }
                st.z0(65, (bArr[i15] >> 7) & 1);
                st.z0(67, (bArr[i15] >> 2) & 1);
                int i20 = bArr[i2 + 8] & 255;
                if (i20 == 0) {
                    st.z0(40, -2);
                } else if (i20 == 255) {
                    st.z0(40, -3);
                } else if (pt.f9203g[37] == 1) {
                    st.z0(40, i20 * 10);
                } else {
                    st.z0(40, i20 * 5);
                }
                int i21 = i2 + 9;
                st.z0(48, (bArr[i21] >> 7) & 1);
                st.z0(46, (bArr[i21] >> 6) & 1);
                st.z0(47, (bArr[i21] >> 5) & 1);
                st.z0(44, (bArr[i21] >> 0) & 15);
                st.z0(43, (bArr[i2 + 10] >> 7) & 1);
                int i22 = i2 + 11;
                st.z0(29, (bArr[i22] >> 4) & 3);
                st.z0(30, (bArr[i22] >> 0) & 3);
                st.z0(31, (bArr[i22] >> 6) & 3);
                st.z0(32, (bArr[i22] >> 2) & 3);
                break;
            case 34:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i23 = i2 + 2;
                int i24 = bArr[i23] & 255;
                int i25 = i2 + 3;
                int i26 = bArr[i25] & 255;
                int i27 = i2 + 4;
                int i28 = bArr[i27] & 255;
                int i29 = i2 + 5;
                int i30 = bArr[i29] & 255;
                if (i24 == 0 && i26 == 0 && i28 == 0 && i30 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i24 || l0.c0.f13058h != i26 || l0.c0.f13059i != i28 || l0.c0.f13060j != i30) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i24;
                l0.c0.f13058h = i26;
                l0.c0.f13059i = i28;
                l0.c0.f13060j = i30;
                u0.d.D2(l0.c0.E0(bArr[i23] & 255));
                u0.d.E2(l0.c0.E0(bArr[i25] & 255));
                u0.d.F2(l0.c0.E0(bArr[i27] & 255));
                u0.d.G2(l0.c0.E0(bArr[i29] & 255));
                break;
            case 36:
                byte b6 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (b6 >> 6) & 1);
                    st.z0(1, (b6 >> 7) & 1);
                } else {
                    st.z0(2, (b6 >> 7) & 1);
                    st.z0(1, (b6 >> 6) & 1);
                }
                st.z0(4, (b6 >> 5) & 1);
                st.z0(3, (b6 >> 4) & 1);
                st.z0(5, (b6 >> 3) & 1);
                st.z0(0, (b6 >> 2) & 1);
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) != 0) {
                    int i31 = i2 + 3;
                    l0.c0.a((bArr[i31] >> 6) & 1, (bArr[i31] >> 7) & 1, 0);
                } else {
                    int i32 = i2 + 3;
                    l0.c0.b((bArr[i32] >> 6) & 1, (bArr[i32] >> 7) & 1, 0);
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f4971j.j();
        u0.c.f17381m.d(this.f4969h);
        l0.b0.p0(this.f4970i);
        st.r0(this.f4967f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 137) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
        } else if (i2 == 1005 && iArr != null && iArr.length > 0) {
            c3(iArr[0]);
        }
    }

    public final void c3(int i2) {
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 3) {
            i2 = 3;
        }
        f4962l = i2;
        if (i2 == 0) {
            z.k.s(227, -58, 2, 64, 1);
        } else if (i2 == 1) {
            z.k.s(227, -58, 2, 64, 0);
        } else if (i2 == 2) {
            z.k.s(227, -58, 2, 64, 2);
        } else if (i2 == 3) {
            z.k.s(227, -58, 2, 64, 3);
        }
        st.z0(Process.MEDIA_UID, f4962l);
        int iB = this.f4971j.b(1, 0);
        int i3 = f4962l;
        if (iB != i3) {
            this.f4971j.g(1, i3);
        }
    }
}
