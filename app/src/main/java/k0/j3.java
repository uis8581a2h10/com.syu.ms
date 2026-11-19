package k0;

import android.drm.DrmManagerClient;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class j3 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6730e = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f6731f = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{8, 4}, new int[]{9, 3}, new int[]{10, 5}, new int[]{11, 2}, new int[]{12, 2}, new int[]{13, 32}, new int[]{14, 33}, new int[]{15, 29}, new int[]{16, -1}, new int[]{17, 3}, new int[]{18, 4}, new int[]{19, 1}, new int[]{20, -1}, new int[]{21, -1}, new int[]{22, 25}, new int[]{129, 40}, new int[]{130, 41}, new int[]{131, 42}, new int[]{132, 43}, new int[]{133, 44}, new int[]{134, 45}, new int[]{135, -1}, new int[]{136, 12}, new int[]{137, 2}, new int[]{138, 54}, new int[]{139, 1}, new int[]{140, 3}, new int[]{141, 4}, new int[]{142, 28}, new int[]{143, 27}, new int[]{144, 5}, new int[]{145, 21}, new int[]{146, 5}, new int[]{147, 18}, new int[]{148, 29}, new int[]{149, 11}, new int[]{150, 5}, new int[]{151, 0}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6732g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6733h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o1.g0 f6734i = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6735j = 5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f6736k = 6;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6737l = 7;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f6738m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f6739n = 9;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f6740o = 10;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f6741p = 11;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f6742q = 12;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6743r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f6744s = new a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f6745t = new b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f6746u = new c();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f6747v = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(j3.this.f6745t);
            j3 j3Var = j3.this;
            j3Var.f6743r = 5;
            j3Var.f6732g = 0;
            j3Var.f6733h = 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j3 j3Var = j3.this;
            int i2 = j3Var.f6743r - 1;
            j3Var.f6743r = i2;
            if (i2 <= 0) {
                l0.b0.p0(j3Var.f6745t);
                j3.this.f6743r = 5;
            } else if (u0.b.f17301a0 == 1) {
                int i3 = pt.f9191a;
                if (i3 == 129) {
                    z.k.s(227, 2, 36, 4, 0);
                } else {
                    if (i3 != 65665) {
                        return;
                    }
                    z.k.s(227, 2, 36, 5, 0);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 10, -53, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, DateFormat.is24HourFormat(App.c()) ? 1 : 0, 0, 0, 0, 0);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j3.this.a3(u0.b.N3);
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
        otVar.f8829f = 0;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        st.A(this.f6746u);
        u0.c.f17392x.a(this.f6747v, 1);
        u0.c.f17381m.a(this.f6744s, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int[][] iArr;
        int i10;
        int[][] iArr2;
        byte b2 = bArr[i2 + 1];
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        }
        if (b2 == 49) {
            int i11 = bArr[i2 + 2] & 255;
            st.z0(10, (i11 >> 6) & 1);
            st.z0(53, (i11 >> 5) & 1);
            st.z0(42, (i11 >> 4) & 1);
            st.z0(13, (i11 >> 3) & 1);
            st.z0(55, (i11 >> 2) & 1);
            st.z0(11, (i11 >> 0) & 1);
            int i12 = bArr[i2 + 3] & 255;
            st.z0(12, (i12 >> 4) & 1);
            st.z0(54, (i12 >> 3) & 1);
            int i13 = bArr[i2 + 4] & 255;
            st.z0(16, (i13 >> 5) & 1);
            st.z0(65, (i13 >> 4) & 1);
            st.z0(51, bArr[i2 + 5] & 255 & 3);
            int i14 = i2 + 6;
            int i15 = bArr[i14] & DhcpPacket.DHCP_DOMAIN_NAME;
            if (i15 == 3) {
                i4 = 0;
                i5 = 0;
                i6 = 1;
            } else if (i15 == 5) {
                i5 = 0;
                i4 = 1;
                i6 = 1;
            } else if (i15 != 6) {
                switch (i15) {
                    case 11:
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                        break;
                    case 12:
                        i4 = 0;
                        i6 = 1;
                        i5 = i6;
                        break;
                    case 13:
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                        break;
                    case 14:
                        i4 = 1;
                        i6 = i4;
                        i5 = i6;
                        break;
                    default:
                        i4 = 0;
                        i6 = i4;
                        i5 = i6;
                        break;
                }
            } else {
                i6 = 0;
                i5 = 0;
                i4 = 1;
            }
            st.z0(19, i4);
            st.z0(20, i6);
            st.z0(18, i5);
            int i16 = (bArr[i14] >> 4) & 15;
            if (i16 == 3) {
                i7 = 0;
                i8 = 0;
                i9 = 1;
            } else if (i16 == 5) {
                i8 = 0;
                i7 = 1;
                i9 = 1;
            } else if (i16 != 6) {
                switch (i16) {
                    case 11:
                        i7 = 0;
                        i9 = 0;
                        i8 = 1;
                        break;
                    case 12:
                        i7 = 0;
                        i9 = 1;
                        i8 = i9;
                        break;
                    case 13:
                        i9 = 0;
                        i7 = 1;
                        i8 = 1;
                        break;
                    case 14:
                        i7 = 1;
                        i9 = i7;
                        i8 = i9;
                        break;
                    default:
                        i7 = 0;
                        i9 = i7;
                        i8 = i9;
                        break;
                }
            } else {
                i9 = 0;
                i8 = 0;
                i7 = 1;
            }
            st.z0(23, i7);
            st.z0(24, i9);
            st.z0(22, i8);
            st.z0(21, bArr[i2 + 7] & 255);
            int i17 = i2 + 8;
            int i18 = bArr[i17] & 255;
            int i19 = i2 + 9;
            int i20 = bArr[i19] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i18 = bArr[i19] & 255;
                i20 = bArr[i17] & 255;
            }
            if (i18 == 254) {
                st.z0(27, -2);
            } else if (i18 == 255) {
                st.z0(27, -3);
            } else {
                int i21 = i18 * 5;
                if (i21 <= 200 || i21 >= 260) {
                    st.z0(27, (i21 / 10) * 10);
                } else {
                    st.z0(27, (i21 / 5) * 5);
                }
            }
            if (i20 == 254) {
                st.z0(28, -2);
            } else if (i20 == 255) {
                st.z0(28, -3);
            } else {
                int i22 = i20 * 5;
                if (i22 <= 200 || i22 >= 260) {
                    st.z0(28, (i22 / 10) * 10);
                } else {
                    st.z0(28, (i22 / 5) * 5);
                }
            }
            if (pt.a()) {
                l0.h0.u(bArr[i2 + 13] & 255);
                return;
            }
            return;
        }
        if (b2 == 104) {
            int i23 = bArr[i2 + 3] & 255;
            st.z0(107, (i23 >> 7) & 1);
            st.z0(108, (i23 >> 6) & 1);
            st.z0(109, (i23 >> 5) & 1);
            st.z0(110, (i23 >> 4) & 1);
            st.z0(111, (i23 >> 3) & 1);
            st.z0(112, (i23 >> 2) & 1);
            st.z0(113, (i23 >> 0) & 3);
            return;
        }
        if (b2 == 121) {
            st.z0(i.a.Theme_actionModeWebSearchDrawable, (bArr[i2 + 5] >> 3) & 1);
            return;
        }
        if (b2 == 33) {
            if (pt.a()) {
                this.f6729d = (bArr[i2 + 2] & 255) | 128;
                byte b3 = bArr[i2 + 3];
                int i24 = 0;
                while (true) {
                    iArr = this.f6731f;
                    if (i24 >= iArr.length) {
                        break;
                    }
                    int i25 = this.f6729d;
                    if (i25 == iArr[i24][0]) {
                        if (i25 == 0) {
                            break;
                        }
                        this.f6730e = i24;
                        break;
                    }
                    i24++;
                }
                if ((b3 & 255) != 0) {
                    if (i24 < iArr.length) {
                        l0.b0.l0(iArr[i24][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i26 = this.f6730e;
                    if (i26 < iArr.length && i26 != 255) {
                        l0.b0.l0(iArr[i26][1], 1);
                    }
                    this.f6730e = 255;
                    return;
                }
            }
            return;
        }
        if (b2 == 34) {
            if (pt.a()) {
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                if (b4 != 1) {
                    if (b4 == 2 && b5 != (i10 = this.f6733h)) {
                        if (b5 > i10) {
                            for (int i27 = 0; i27 < b5 - this.f6733h; i27++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                        } else if (b5 < i10) {
                            for (int i28 = 0; i28 < this.f6733h - b5; i28++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                        }
                        this.f6733h = b5;
                        return;
                    }
                    return;
                }
                int i29 = this.f6732g;
                if (b5 != i29) {
                    if (b5 > i29) {
                        for (int i30 = 0; i30 < b5 - this.f6732g; i30++) {
                            l0.b0.l0(7, 0);
                        }
                        l0.b0.l0(7, 1);
                    } else if (b5 < i29) {
                        for (int i31 = 0; i31 < this.f6732g - b5; i31++) {
                            l0.b0.l0(8, 0);
                        }
                        l0.b0.l0(8, 1);
                    }
                    this.f6732g = b5;
                    return;
                }
                return;
            }
            return;
        }
        if (b2 == 65) {
            if (pt.a()) {
                u0.d.R2(l0.h0.o(bArr[i2 + 2] & 255));
                u0.d.S2(l0.h0.o(bArr[i2 + 3] & 255));
                u0.d.T2(l0.h0.o(bArr[i2 + 4] & 255));
                u0.d.U2(l0.h0.o(bArr[i2 + 5] & 255));
                int i32 = i2 + 6;
                int i33 = bArr[i32] & 255;
                int i34 = i2 + 7;
                int i35 = bArr[i34] & 255;
                int i36 = i2 + 8;
                int i37 = bArr[i36] & 255;
                int i38 = i2 + 9;
                int i39 = bArr[i38] & 255;
                if (i33 >= 7 && i35 >= 7 && i37 >= 7 && i39 >= 7) {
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
                u0.d.D2(l0.h0.o(bArr[i32] & 255));
                u0.d.E2(l0.h0.o(bArr[i34] & 255));
                u0.d.F2(l0.h0.o(bArr[i36] & 255));
                u0.d.G2(l0.h0.o(bArr[i38] & 255));
                return;
            }
            return;
        }
        if (b2 == 66) {
            st.z0(114, (bArr[i2 + 3] & 255) | ((bArr[i2 + 2] << 8) & 65280));
            return;
        }
        switch (b2) {
            case 17:
                int i40 = i2 + 4;
                int i41 = bArr[i40] & 255;
                int i42 = i2 + 5;
                int i43 = bArr[i42] & 255;
                if (i41 == 20 && i43 == 1) {
                    pt.f9201f[115].s(115, new int[]{1}, null, null);
                } else if (i41 == 21 && i43 == 1) {
                    pt.f9201f[116].s(116, new int[]{1}, null, null);
                } else if (i41 == 16 && i43 == 1) {
                    a.i.A();
                }
                if (pt.a()) {
                    byte b6 = bArr[i40];
                    byte b7 = bArr[i42];
                    this.f6728c = b6 & 255;
                    int i44 = 0;
                    while (true) {
                        iArr2 = this.f6731f;
                        if (i44 < iArr2.length) {
                            int i45 = this.f6728c;
                            if (i45 != iArr2[i44][0]) {
                                i44++;
                            } else if (i45 != 0) {
                                this.f6727b = i44;
                            }
                        }
                    }
                    if ((b7 & 255) == 0) {
                        int i46 = this.f6727b;
                        if (i46 < iArr2.length && i46 != 255) {
                            l0.b0.l0(iArr2[i46][1], 1);
                        }
                        this.f6727b = 255;
                    } else if (i44 < iArr2.length) {
                        l0.b0.l0(iArr2[i44][1], 0);
                    }
                    st.i(bArr[i2 + 9], bArr[i2 + 8], true, 540);
                }
                break;
            case 18:
                byte b8 = bArr[i2 + 4];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b8 >> 6) & 1);
                    st.z0(2, (b8 >> 7) & 1);
                } else {
                    st.z0(1, (b8 >> 7) & 1);
                    st.z0(2, (b8 >> 6) & 1);
                }
                st.z0(3, (b8 >> 5) & 1);
                st.z0(4, (b8 >> 4) & 1);
                st.z0(5, (b8 >> 3) & 1);
                break;
            case 19:
                st.z0(102, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                st.z0(103, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                st.z0(98, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] & 255) << 8));
                break;
            case 20:
                st.z0(104, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                st.z0(99, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                st.z0(100, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] & 255) << 8));
                break;
            case 21:
                st.z0(101, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                st.z0(105, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                st.z0(106, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] & 255) << 8));
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f6746u);
        u0.c.f17392x.d(this.f6747v);
        u0.c.f17381m.d(this.f6744s);
        l0.b0.p0(this.f6745t);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 244) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] != 0) {
                iArr[0] = 1;
            }
            c3(1, iArr[0]);
        }
        if (i2 == 1) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] != 0) {
                iArr[0] = 1;
            }
            c3(2, iArr[0]);
            return;
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] != 0) {
                iArr[0] = 1;
            }
            c3(3, 0);
            return;
        }
        if (i2 == 3) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] != 0) {
                iArr[0] = 1;
            }
            c3(4, iArr[0]);
            return;
        }
        if (i2 == 4) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] != 0) {
                iArr[0] = 1;
            }
            c3(5, iArr[0]);
            return;
        }
        if (i2 == 5) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] < 0) {
                iArr[0] = 0;
            } else if (iArr[0] > 3) {
                iArr[0] = 3;
            }
            c3(6, iArr[0]);
            return;
        }
        if (i2 == 9) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] != 0) {
                iArr[0] = 1;
            }
            c3(12, iArr[0]);
            return;
        }
        if (i2 == 10) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] != 0) {
                iArr[0] = 1;
            }
            c3(13, iArr[0]);
            return;
        }
        if (i2 == 24) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            e3(iArr[0]);
            return;
        }
        if (i2 == 101) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            d3(125, iArr[0], iArr[1]);
            return;
        }
        if (i2 != 104) {
            return;
        }
        int i3 = iArr[0];
        if (i3 == 2) {
            f3(iArr[1], 5, 200, iArr[0]);
            return;
        }
        if (i3 == 3) {
            f3(iArr[1], 6, 201, iArr[0]);
            return;
        }
        switch (i3) {
            case 11:
                f3(iArr[1], 7, 202, iArr[0]);
                break;
            case 12:
                f3(iArr[1], 8, 203, iArr[0]);
                break;
            case 13:
                f3(iArr[1], 9, 204, iArr[0]);
                break;
            case 14:
                f3(iArr[1], 10, 205, iArr[0]);
                break;
            case 15:
                f3(iArr[1], 11, 206, iArr[0]);
                break;
            case 16:
                f3(iArr[1], 12, 207, iArr[0]);
                break;
        }
    }

    public final void a3(int i2) {
        int[] iArr = new int[5];
        iArr[0] = 227;
        iArr[1] = 2;
        iArr[2] = -102;
        iArr[3] = 1;
        iArr[4] = i2 != 0 ? 2 : 1;
        z.k.s(iArr);
    }

    public final void c3(int i2, int i3) {
        z.k.s(227, 2, 109, (byte) i2, (byte) i3);
    }

    public final void d3(int i2, int i3, int i4) {
        z.k.s(227, 2, (byte) i2, (byte) i3, (byte) i4);
    }

    public final void e3(int i2) {
        byte b2 = (byte) i2;
        z.k.s(227, 4, 27, b2, b2, 1, -1);
    }

    public final void f3(int i2, int i3, int i4, int i5) {
        z.k.s(227, 2, -83, (byte) i5, (byte) i2);
        st.z0(i4, i2);
        if (this.f6734i.b(i3, 0) != i2) {
            this.f6734i.g(i3, i2);
        }
    }
}
