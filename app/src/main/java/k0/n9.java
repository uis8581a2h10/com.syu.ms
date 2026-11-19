package k0;

import android.drm.DrmManagerClient;
import android.media.videoeditor.MediaProperties;
import android.net.dhcp.DhcpPacket;
import android.os.Process;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class n9 extends nt {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f8265s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f8266t;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8271f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o1.g0 f8267b = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8268c = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8272g = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[][] f8273h = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, -1}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 2}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[][] f8274i = {new int[]{1, 25}, new int[]{2, 28}, new int[]{3, 27}, new int[]{4, 21}, new int[]{9, 12}, new int[]{10, 40}, new int[]{11, 41}, new int[]{12, 42}, new int[]{13, 43}, new int[]{14, 44}, new int[]{15, 45}, new int[]{17, 11}, new int[]{21, 39}, new int[]{22, 38}, new int[]{37, 1}, new int[]{40, 18}, new int[]{45, 9}, new int[]{54, 1}, new int[]{56, 2}, new int[]{57, 64}, new int[]{63, 13}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8275j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8276k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f8277l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8278m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8279n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f8280o = new b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8281p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f8282q = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f8283r = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 10, -53, -128, (byte) time.hour, (byte) time.minute, 0, 0, DateFormat.is24HourFormat(App.c()) ? (byte) 1 : (byte) 0, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, 0);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n9.this.f8278m = u0.b.f17354s0 % MediaProperties.HEIGHT_360;
            if (n9.this.f8279n != n9.this.f8278m) {
                n9 n9Var = n9.this;
                n9Var.f8279n = n9Var.f8278m;
                z.k.s(227, 5, 228, 0, 0, (n9.this.f8278m >> 8) & 255, n9.this.f8278m & 255, 0);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n9 n9Var = n9.this;
            n9Var.f8275j = 0;
            n9Var.f8276k = 0;
            l0.b0.b(n9Var.f8283r);
            n9.this.f8281p = 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n9 n9Var = n9.this;
            int i2 = n9Var.f8281p - 1;
            n9Var.f8281p = i2;
            if (i2 <= 0) {
                l0.b0.p0(n9Var.f8283r);
                n9.this.f8281p = 5;
            }
            if (u0.b.f17301a0 == 1) {
                int i3 = pt.f9191a;
                if (i3 == 260 || i3 == 65796 || i3 == 131332) {
                    n9Var.l3(36, 1, 14);
                    return;
                }
                switch (pt.f9195c) {
                    case 3:
                        n9Var.l3(36, 2, 14);
                        break;
                    case 4:
                        n9Var.l3(36, 4, 14);
                        break;
                    case 5:
                    case 6:
                        n9Var.l3(36, 6, 14);
                        break;
                    case 7:
                        n9Var.l3(36, 7, 14);
                        n9 n9Var2 = n9.this;
                        n9Var2.j3(n9Var2.f8267b.b(1, 0));
                        break;
                    case 8:
                    default:
                        n9Var.l3(36, 2, 14);
                        break;
                    case 9:
                        n9Var.l3(36, 8, 14);
                        break;
                    case 10:
                        n9Var.j3(n9Var.f8267b.b(1, 0));
                        n9.this.l3(36, 9, 14);
                        break;
                    case 11:
                        n9Var.l3(36, 10, 14);
                        break;
                    case 12:
                        n9Var.j3(n9Var.f8267b.b(1, 0));
                        n9.this.l3(36, 11, 14);
                        break;
                    case 13:
                        n9Var.l3(36, 12, 14);
                        break;
                    case 14:
                        n9Var.l3(36, 13, 14);
                        break;
                    case 15:
                        n9Var.l3(36, 14, 14);
                        break;
                    case 16:
                        n9Var.l3(36, 15, 14);
                        break;
                }
            }
        }
    }

    public static int a3(int i2) {
        if (i2 == 255) {
            return 10;
        }
        return (i2 - 25) / 10;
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
        otVar.f8838o = 0;
        otVar.f8841r = 0;
        otVar.f8832i = 0;
        this.f8267b.a();
        u0.c.f17381m.a(this.f8282q, 1);
        switch (pt.f9191a) {
            case 289:
            case 65825:
            case 131361:
            case 196897:
            case 262433:
                this.f8513a.f8832i = 1;
                break;
            case 459041:
                o1.h.f16860a.a(this.f8280o, 1);
                st.A(this.f8277l);
                break;
            case 590113:
            case 721185:
                this.f8513a.f8832i = 1;
                st.A(this.f8277l);
                break;
            case 655649:
            case 786721:
            case 852257:
            case 917793:
            case 1048865:
                this.f8513a.f8832i = 1;
                st.A(this.f8277l);
                break;
            case 983329:
                ot otVar2 = this.f8513a;
                otVar2.f8832i = 1;
                otVar2.f8841r = 1;
                st.A(this.f8277l);
                break;
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        byte b2 = bArr[i2 + 1];
        if (b2 == -106) {
            byte b3 = bArr[i2 + 3];
            st.z0(98, (b3 >> 7) & 1);
            st.z0(99, (b3 >> 6) & 1);
            st.z0(100, (b3 >> 4) & 3);
            st.z0(101, (b3 >> 3) & 1);
            st.z0(144, (b3 >> 2) & 1);
            st.z0(145, (b3 >> 0) & 3);
            byte b4 = bArr[i2 + 4];
            st.z0(102, (b4 >> 7) & 1);
            st.z0(103, (b4 >> 6) & 1);
            st.z0(104, (b4 >> 5) & 1);
            st.z0(105, (b4 >> 4) & 1);
            st.z0(106, (bArr[i2 + 5] & 255) * 10);
            st.z0(107, bArr[i2 + 6] & 255);
            st.z0(108, bArr[i2 + 7] & 255);
            st.z0(109, bArr[i2 + 8] & 255);
            st.z0(110, bArr[i2 + 9] & 255);
            byte b5 = bArr[i2 + 10];
            st.z0(111, (b5 >> 7) & 1);
            st.z0(112, (b5 >> 6) & 1);
            st.z0(113, (b5 >> 5) & 1);
            st.z0(114, (b5 >> 4) & 1);
            st.z0(115, (b5 >> 3) & 1);
            st.z0(116, (b5 >> 2) & 1);
            st.z0(117, (b5 >> 1) & 1);
            byte b6 = bArr[i2 + 11];
            st.z0(118, (b6 >> 6) & 3);
            st.z0(119, (b6 >> 5) & 1);
            st.z0(120, (b6 >> 4) & 1);
            st.z0(121, (b6 >> 2) & 3);
            st.z0(127, (b6 >> 1) & 1);
            st.z0(146, (b6 >> 0) & 1);
            byte b7 = bArr[i2 + 12];
            st.z0(147, (b7 >> 6) & 3);
            int i11 = b7 >> 3;
            st.z0(148, i11 & 3);
            st.z0(149, i11 & 1);
            st.z0(150, (b7 >> 2) & 1);
            st.z0(122, (b7 >> 0) & 1);
            int i12 = i2 + 13;
            st.z0(151, (bArr[i12] >> 7) & 1);
            st.z0(152, (bArr[i12] >> 6) & 1);
            st.z0(153, (bArr[i12] >> 5) & 1);
            st.z0(154, (bArr[i12] >> 4) & 1);
            st.z0(155, (bArr[i12] >> 0) & 15);
            return;
        }
        if (b2 == -24) {
            byte b8 = bArr[i2 + 3];
            if (b8 == 1) {
                st.z0(Process.MEDIA_UID, 0);
            } else if (b8 == 3) {
                st.z0(Process.MEDIA_UID, 1);
            } else if (b8 == 7) {
                st.z0(Process.MEDIA_UID, 2);
            } else if (b8 == 8) {
                st.z0(Process.MEDIA_UID, 3);
            }
            if (pt.a() && pt.f9191a == 196897) {
                if ((bArr[i2 + 2] & 255) == 1) {
                    st.a(1);
                    return;
                } else {
                    st.a(0);
                    return;
                }
            }
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 37) {
            st.z0(126, bArr[i2 + 2] & 255);
            return;
        }
        if (b2 == 62) {
            st.z0(129, bArr[i2 + 8] & 255);
            return;
        }
        if (b2 == 97) {
            int i13 = i2 + 2;
            st.z0(156, (bArr[i13] >> 7) & 1);
            st.z0(157, (bArr[i13] >> 6) & 1);
            st.z0(158, (bArr[i13] >> 4) & 3);
            st.z0(159, (bArr[i13] >> 3) & 1);
            st.z0(160, (bArr[i13] >> 2) & 1);
            st.z0(161, (bArr[i13] >> 1) & 1);
            st.z0(162, (bArr[i13] >> 0) & 1);
            int i14 = i2 + 3;
            st.z0(163, (bArr[i14] >> 4) & 7);
            st.z0(164, (bArr[i14] >> 1) & 7);
            st.z0(165, (bArr[i14] >> 0) & 1);
            int i15 = i2 + 4;
            st.z0(166, (bArr[i15] >> 3) & 1);
            st.z0(167, (bArr[i15] >> 2) & 1);
            st.z0(168, (bArr[i15] >> 1) & 1);
            st.z0(169, (bArr[i15] >> 0) & 1);
            int i16 = i2 + 5;
            st.z0(170, (bArr[i16] >> 6) & 1);
            st.z0(171, (bArr[i16] >> 5) & 1);
            st.z0(172, (bArr[i16] >> 4) & 1);
            st.z0(173, (bArr[i16] >> 3) & 1);
            st.z0(174, (bArr[i16] >> 2) & 1);
            st.z0(175, (bArr[i16] >> 1) & 1);
            st.z0(176, (bArr[i16] >> 0) & 1);
            int i17 = i2 + 6;
            st.z0(177, (bArr[i17] >> 7) & 1);
            st.z0(178, (bArr[i17] >> 6) & 1);
            st.z0(179, (bArr[i17] >> 4) & 3);
            st.z0(180, (bArr[i17] >> 3) & 1);
            st.z0(181, (bArr[i17] >> 1) & 3);
            st.z0(182, (bArr[i17] >> 0) & 1);
            int i18 = i2 + 7;
            st.z0(183, (bArr[i18] >> 1) & 1);
            st.z0(184, (bArr[i18] >> 0) & 1);
            int i19 = i2 + 8;
            st.z0(185, (bArr[i19] >> 2) & 3);
            st.z0(186, (bArr[i19] >> 0) & 3);
            return;
        }
        if (b2 == 103) {
            st.z0(130, bArr[i2 + 2] & 255);
            st.z0(131, bArr[i2 + 3] & 255);
            st.z0(132, bArr[i2 + 4] & 255);
            st.z0(133, bArr[i2 + 5] & 255);
            st.z0(134, bArr[i2 + 6] & 255);
            int i20 = i2 + 7;
            st.z0(135, (bArr[i20] >> 7) & 1);
            st.z0(136, (bArr[i20] >> 6) & 1);
            st.z0(137, (bArr[i20] >> 5) & 1);
            st.z0(138, (bArr[i20] >> 4) & 1);
            st.z0(139, (bArr[i20] >> 3) & 1);
            st.z0(140, (bArr[i20] >> 2) & 1);
            st.z0(141, (bArr[i20] >> 1) & 1);
            st.z0(142, (bArr[i20] >> 0) & 1);
            return;
        }
        if (b2 == 17) {
            byte b9 = bArr[i2 + 4];
            byte b10 = bArr[i2 + 5];
            this.f8270e = b9 & 255;
            int i21 = 0;
            while (true) {
                iArr = this.f8273h;
                if (i21 >= iArr.length) {
                    break;
                }
                int i22 = this.f8270e;
                if (i22 == iArr[i21][0]) {
                    if (i22 == 0) {
                        break;
                    }
                    this.f8269d = i21;
                    break;
                }
                i21++;
            }
            if ((b10 & 255) == 0) {
                int i23 = this.f8269d;
                if (i23 < iArr.length) {
                    l0.b0.l0(iArr[i23][1], 1);
                }
                this.f8269d = 255;
            } else if (i21 < iArr.length) {
                l0.b0.l0(iArr[i21][1], 0);
            }
            st.i(bArr[i2 + 9], bArr[i2 + 8], true, 5500);
            return;
        }
        if (b2 == 18) {
            int i24 = bArr[i2 + 4] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (i24 >> 6) & 1);
                st.z0(2, (i24 >> 7) & 1);
            } else {
                st.z0(1, (i24 >> 7) & 1);
                st.z0(2, (i24 >> 6) & 1);
            }
            st.z0(3, (i24 >> 5) & 1);
            st.z0(4, (i24 >> 4) & 1);
            st.z0(5, (i24 >> 3) & 1);
            st.z0(0, (i24 >> 2) & 1);
            return;
        }
        if (b2 == 33) {
            this.f8271f = (bArr[i2 + 2] & 255) | 128;
            byte b11 = bArr[i2 + 3];
            int i25 = 0;
            while (true) {
                iArr2 = this.f8274i;
                if (i25 >= iArr2.length) {
                    break;
                }
                int i26 = this.f8271f;
                if (i26 == iArr2[i25][0]) {
                    if (i26 == 0) {
                        break;
                    }
                    this.f8272g = i25;
                    break;
                }
                i25++;
            }
            if ((b11 & 255) != 0) {
                if (i25 < iArr2.length) {
                    l0.b0.l0(iArr2[i25][1], 0);
                    return;
                }
                return;
            }
            int i27 = this.f8272g;
            if (i27 < iArr2.length) {
                i4 = 255;
                if (i27 != 255) {
                    l0.b0.l0(iArr2[i27][1], 1);
                }
            } else {
                i4 = 255;
            }
            this.f8272g = i4;
            return;
        }
        if (b2 == 34) {
            byte b12 = bArr[i2 + 2];
            byte b13 = bArr[i2 + 3];
            if (b12 != 1) {
                if (b12 == 2 && b13 != (i5 = this.f8276k)) {
                    if (b13 > i5) {
                        for (int i28 = 0; i28 < b13 - this.f8276k; i28++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                    } else if (b13 < i5) {
                        for (int i29 = 0; i29 < this.f8276k - b13; i29++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                    }
                    this.f8276k = b13;
                    return;
                }
                return;
            }
            int i30 = this.f8275j;
            if (b13 != i30) {
                if (b13 > i30) {
                    for (int i31 = 0; i31 < b13 - this.f8275j; i31++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                } else if (b13 < i30) {
                    for (int i32 = 0; i32 < this.f8275j - b13; i32++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                }
                this.f8275j = b13;
                return;
            }
            return;
        }
        if (b2 != 49) {
            if (b2 == 50) {
                int i33 = bArr[i2 + 4] & 255;
                int i34 = bArr[i2 + 5] & 255;
                int i35 = bArr[i2 + 6] & 255;
                int i36 = bArr[i2 + 7] & 255;
                st.z0(123, (i33 << 8) | i34);
                st.z0(124, i36 | (i35 << 8));
                return;
            }
            if (b2 == 65) {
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
            if (b2 != 66) {
                return;
            }
            u0.d.O2(a3(bArr[i2 + 2] & 255));
            u0.d.Q2(a3(bArr[i2 + 3] & 255));
            u0.d.P2(a3(bArr[i2 + 4] & 255));
            u0.d.N2(a3(bArr[i2 + 5] & 255));
            u0.d.I2(a3(bArr[i2 + 6] & 255));
            u0.d.K2(a3(bArr[i2 + 7] & 255));
            u0.d.J2(a3(bArr[i2 + 8] & 255));
            u0.d.H2(a3(bArr[i2 + 9] & 255));
            return;
        }
        int i37 = bArr[i2 + 2] & 255;
        int i38 = bArr[i2 + 3] & 255;
        int i39 = bArr[i2 + 4] & 255;
        int i40 = bArr[i2 + 5] & 255;
        int i41 = bArr[i2 + 6] & 255;
        int i42 = bArr[i2 + 7] & 255;
        int i43 = i2 + 8;
        int i44 = bArr[i43] & 255;
        int i45 = i2 + 9;
        int i46 = bArr[i45] & 255;
        st.z0(10, (i37 >> 6) & 1);
        st.z0(53, (i37 >> 5) & 1);
        st.z0(14, (i37 >> 2) & 1);
        st.z0(11, i37 & 3);
        st.z0(58, (i38 >> 7) & 1);
        int[] iArr3 = new int[1];
        iArr3[0] = ((i38 >> 4) & 3) == 0 ? 1 : 0;
        st.z0(12, iArr3);
        st.z0(13, (i38 >> 3) & 1);
        st.z0(16, (i39 >> 5) & 1);
        st.z0(65, (i39 >> 4) & 1);
        st.z0(30, (i39 >> 2) & 3);
        st.z0(29, i39 & 3);
        st.z0(32, (i40 >> 6) & 3);
        st.z0(31, (i40 >> 4) & 3);
        int i47 = i41 & 255;
        if (i47 == 3) {
            i6 = 0;
            i7 = 0;
            i8 = 1;
        } else if (i47 != 12) {
            if (i47 == 5) {
                i6 = 0;
                i7 = 1;
            } else if (i47 != 6) {
                i6 = 0;
                i7 = 0;
            } else {
                i6 = 0;
                i8 = 0;
                i7 = 1;
            }
            i8 = i7;
        } else {
            i7 = 0;
            i6 = 1;
            i8 = 1;
        }
        st.z0(18, i6);
        st.z0(19, i7);
        st.z0(20, i8);
        st.z0(21, i42 & 255);
        int i48 = pt.f9191a;
        if (i48 == 260 || i48 == 65796 || i48 == 131332 || i48 == 590113 || i48 == 655649 || i48 == 721185 || i48 == 786721 || i48 == 852257 || i48 == 1048865) {
            int i49 = i46;
            int i50 = i44;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                byte b14 = bArr[i45];
                i49 = bArr[i43];
                i50 = b14;
            }
            int i51 = i50 & 255;
            if (i51 == 254) {
                st.z0(27, -2);
            } else if (i51 != 255) {
                st.z0(27, i51 * 5);
            } else {
                st.z0(27, -3);
            }
            int i52 = i49 & 255;
            if (i52 == 254) {
                st.z0(28, -2);
            } else if (i52 != 255) {
                st.z0(28, i52 * 5);
            } else {
                st.z0(28, -3);
            }
        } else {
            int i53 = i44 & 255;
            if (i53 == 254) {
                st.z0(27, -2);
                st.z0(28, -2);
            } else if (i53 != 255) {
                int i54 = i53 * 5;
                st.z0(27, i54);
                st.z0(28, i54);
            } else {
                st.z0(27, -3);
                st.z0(28, -3);
            }
        }
        if (pt.f9191a == 721185) {
            int i55 = i2 + 10;
            st.z0(42, (bArr[i55] >> 6) & 1);
            st.z0(43, (bArr[i55] >> 4) & 1);
            int i56 = bArr[i55] & DhcpPacket.DHCP_DOMAIN_NAME;
            if (i56 == 1) {
                i9 = 0;
                i10 = 1;
            } else if (i56 != 2) {
                i9 = i56 != 3 ? 0 : 1;
                i10 = i9;
            } else {
                i10 = 0;
                i9 = 1;
            }
            st.z0(46, i9);
            st.z0(47, i10);
            st.z0(44, bArr[i2 + 11] & 255);
            int i57 = i2 + 12;
            int i58 = bArr[i57] & 255;
            if (i58 == 254) {
                st.z0(40, -2);
            } else if (i58 != 255) {
                st.z0(40, (bArr[i57] & 255) * 5);
            } else {
                st.z0(40, -3);
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f8267b.j();
        u0.c.f17381m.d(this.f8282q);
        l0.b0.p0(this.f8283r);
        o1.h.f16860a.d(this.f8280o);
        st.r0(this.f8277l);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 187) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 1) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            l3(59, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            l3(155, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 4) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            l3(61, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 5) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            z.k.s(227, 10, 110, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], 0, 0, 0, 0);
            return;
        }
        if (i2 == 6) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            j3(iArr[1]);
            return;
        }
        if (i2 != 1005) {
            if (i2 != 1029) {
                return;
            }
            int iW = (iArr[1] * 1024) / a.f.w();
            int i3 = (iArr[2] * 1000) / a.f.i();
            if (T2(iArr, 2) && iArr[0] == 0) {
                z.k.s(227, 6, 44, 1, (iW >> 8) & 255, iW & 255, (i3 >> 8) & 255, i3 & 255, 0);
                return;
            }
            return;
        }
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        int i4 = iArr[0];
        if (i4 == 1) {
            i3(3);
            return;
        }
        if (i4 == 2) {
            i3(7);
        } else if (i4 != 3) {
            i3(1);
        } else {
            i3(8);
        }
    }

    public final void i3(int i2) {
        f8265s = i2;
        z.k.s(227, 2, -14, 7, (byte) i2);
    }

    public final void j3(int i2) {
        f8266t = i2;
        z.k.s(227, 2, 109, 1, (byte) i2);
        st.z0(143, f8266t);
        int iB = this.f8267b.b(1, 0);
        int i3 = f8266t;
        if (iB != i3) {
            this.f8267b.g(1, i3);
        }
    }

    public final void k3(int i2, byte b2, int... iArr) {
        int i3 = b2 & 255;
        if (i3 < iArr.length) {
            throw new IllegalArgumentException("params data length > size!");
        }
        int[] iArr2 = new int[i3 + 3];
        iArr2[0] = -29;
        iArr2[1] = b2;
        iArr2[2] = (byte) i2;
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            iArr2[3 + i4] = (byte) (iArr[i4] & 255);
        }
        z.k.s(iArr2);
    }

    public final void l3(int i2, int... iArr) {
        if ((iArr.length > 0) && (iArr != null)) {
            k3(i2, (byte) iArr.length, iArr);
        }
    }
}
