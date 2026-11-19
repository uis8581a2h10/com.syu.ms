package k0;

import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public class nh extends nt {
    public static int A = 1000;
    public static int B = 0;
    public static int C = 1000;
    public static int D = 0;
    public static int E = 1000;
    public static int F = 0;
    public static int G = 0;
    public static int H = 0;
    public static int I = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f8333y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f8334z = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8347n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o1.g0 f8335b = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8336c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8337d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8338e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8339f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8340g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8341h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f8342i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f8343j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8344k = 9;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8345l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f8346m = 11;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8348o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int[][] f8349p = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{8, 12}, new int[]{9, 13}, new int[]{10, 18}, new int[]{11, 26}, new int[]{32, 54}, new int[]{33, 5}, new int[]{34, 1}, new int[]{35, 21}, new int[]{36, 34}, new int[]{37, 35}, new int[]{38, 32}, new int[]{39, 33}, new int[]{40, 29}, new int[]{41, 0}, new int[]{42, 6}, new int[]{240, 7}, new int[]{i.a.Theme_actionModeShareDrawable, 8}, new int[]{i.a.Theme_actionModeFindDrawable, 31}, new int[]{i.a.Theme_actionModeWebSearchDrawable, 30}};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8350q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f8351r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f8352s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public byte f8353t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f8354u = new b();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8355v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Runnable f8356w = new c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Runnable f8357x = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / 10000;
            byte b2 = DateFormat.is24HourFormat(App.c()) ? (byte) 1 : (byte) 0;
            if (nh.this.f8352s == millis && nh.this.f8353t == b2) {
                return;
            }
            nh.this.f8352s = millis;
            nh.this.f8353t = b2;
            byte b3 = (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN);
            byte b4 = (byte) (time.month + 1);
            byte b5 = (byte) time.monthDay;
            byte b6 = (byte) time.hour;
            byte b7 = (byte) time.minute;
            if (b2 == 1) {
                z.k.s(227, 198, 6, 0, 0, 0, 0, 0, 0);
            } else if (b2 == 0) {
                z.k.s(227, 198, 6, 0, 1, 0, 0, 0, 0);
            }
            z.k.s(227, 198, 6, 1, b3, b4, b5, b6, b7);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1 || o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                z.k.s(227, 131, 2, 7, 0);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(nh.this.f8357x);
            nh.this.f8355v = 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            nh nhVar = nh.this;
            int i2 = nhVar.f8355v - 1;
            nhVar.f8355v = i2;
            if (i2 <= 0) {
                l0.b0.p0(nhVar.f8357x);
                nh.this.f8355v = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 131, 2, 16, 0);
                nh nhVar2 = nh.this;
                nhVar2.e3(nhVar2.f8335b.b(1, 0));
                nh nhVar3 = nh.this;
                nhVar3.c3(nhVar3.f8335b.b(2, 1));
                nh nhVar4 = nh.this;
                nhVar4.d3(nhVar4.f8335b.b(3, 1000));
                nh nhVar5 = nh.this;
                nhVar5.g3(nhVar5.f8335b.b(4, 0));
                nh nhVar6 = nh.this;
                nhVar6.f3(nhVar6.f8335b.b(5, 1000));
                nh nhVar7 = nh.this;
                nhVar7.b3(nhVar7.f8335b.b(6, 0));
                nh nhVar8 = nh.this;
                nhVar8.a3(nhVar8.f8335b.b(7, 1000));
                if (nh.f8333y != 1) {
                    st.z0(171, 0);
                    return;
                }
                Time time = new Time(Time.getCurrentTimezone());
                time.setToNow();
                if (nh.this.h3(nh.G, (((byte) time.monthDay) & 255) | ((((byte) (time.year + DrmManagerClient.ERROR_UNKNOWN)) << 16) & Spanned.SPAN_PRIORITY) | ((((byte) (time.month + 1)) << 8) & 65280), nh.f8334z)) {
                    st.z0(171, 1);
                } else {
                    st.z0(171, 0);
                }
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
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        this.f8335b.a();
        u0.c.f17381m.a(this.f8356w, 1);
        st.A(this.f8351r);
        st.y(this.f8354u);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        String str;
        byte b2 = bArr[i2];
        if (b2 == 1) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f8348o = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f8349p;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f8348o;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f8347n = i4;
                    break;
                }
                i4++;
            }
            int i6 = this.f8348o;
            if (i6 == 3) {
                if ((255 & b4) == 1) {
                    if (u0.b.D == 13) {
                        z.k.s(227, 130, 1, 4);
                        return;
                    } else {
                        l0.b0.l0(4, 0);
                        l0.b0.l0(4, 1);
                        return;
                    }
                }
                return;
            }
            if (i6 == 4) {
                if ((b4 & 255) == 1) {
                    if (u0.b.D == 13) {
                        z.k.s(227, 130, 1, 5);
                        return;
                    } else {
                        l0.b0.l0(3, 0);
                        l0.b0.l0(3, 1);
                        return;
                    }
                }
                return;
            }
            switch (i6) {
                case 240:
                    int i7 = 0;
                    int i8 = 0;
                    while (i8 < (b4 & 255)) {
                        l0.b0.l0(7, i7);
                        i8++;
                        i7 = 0;
                    }
                    l0.b0.l0(7, 1);
                    break;
                case i.a.Theme_actionModeShareDrawable /* 241 */:
                    for (int i9 = 0; i9 < (b4 & 255); i9++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    break;
                case i.a.Theme_actionModeFindDrawable /* 242 */:
                    for (int i10 = 0; i10 < (b4 & 255); i10++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                    break;
                case i.a.Theme_actionModeWebSearchDrawable /* 243 */:
                    for (int i11 = 0; i11 < (b4 & 255); i11++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                    break;
                default:
                    int i12 = b4 & 255;
                    if (i12 == 1) {
                        if (i4 < iArr.length) {
                            l0.b0.l0(iArr[i4][1], 0);
                        }
                    } else if (i12 == 0) {
                        int i13 = this.f8347n;
                        if (i13 < iArr.length && i13 != 255) {
                            l0.b0.l0(iArr[i13][1], 1);
                        }
                        this.f8347n = 255;
                    }
                    break;
            }
            return;
        }
        if (b2 == 2) {
            int i14 = bArr[i2 + 2] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i14 >> 7) & 1);
                st.z0(1, (i14 >> 6) & 1);
            } else {
                st.z0(2, (i14 >> 6) & 1);
                st.z0(1, (i14 >> 7) & 1);
            }
            st.z0(4, (i14 >> 4) & 1);
            st.z0(3, (i14 >> 5) & 1);
            st.z0(5, (i14 >> 3) & 1);
            int i15 = i2 + 4;
            if (this.f8350q != ((bArr[i15] >> 7) & 1)) {
                int i16 = (bArr[i15] >> 7) & 1;
                this.f8350q = i16;
                if (i16 == 0) {
                    st.i(0, 0, false, 540);
                    return;
                }
                return;
            }
            return;
        }
        if (b2 == 16) {
            int i17 = i2 + 3;
            int i18 = i2 + 4;
            int i19 = i2 + 5;
            st.z0(51, ((bArr[i17] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i18] << 8) & 65280) | (bArr[i19] & 255));
            st.z0(162, ((bArr[i17] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i18] << 8) & 65280) | (bArr[i19] & 255));
            if (f8333y == 1) {
                int i20 = pt.f9203g[162];
                int i21 = F;
                if (i20 <= A + i21 || i21 == 0) {
                    st.z0(170, 0);
                } else {
                    st.z0(170, 1);
                }
            } else {
                st.z0(170, 0);
            }
            if (B == 1) {
                int i22 = pt.f9203g[162];
                int i23 = H;
                if (i22 <= C + i23 || i23 == 0) {
                    st.z0(172, 0);
                } else {
                    st.z0(172, 1);
                }
            } else {
                st.z0(172, 0);
            }
            if (D == 1) {
                int i24 = pt.f9203g[162];
                int i25 = I;
                if (i24 <= E + i25 || i25 == 0) {
                    st.z0(173, 0);
                } else {
                    st.z0(173, 1);
                }
            } else {
                st.z0(173, 0);
            }
        } else if (b2 == 17) {
            st.z0(45, bArr[i2 + 2] & 255);
        } else if (b2 == 37) {
            int i26 = bArr[i2 + 2] & 255;
            st.z0(60, (i26 >> 7) & 1);
            st.z0(61, (i26 >> 6) & 1);
            st.z0(62, (i26 >> 5) & 1);
            st.z0(63, (i26 >> 2) & 1);
            st.z0(64, (i26 >> 0) & 3);
            st.z0(55, bArr[i2 + 3] & 255);
            st.z0(56, bArr[i2 + 4] & 255);
            st.z0(57, bArr[i2 + 5] & 255);
            st.z0(58, bArr[i2 + 6] & 255);
            st.z0(59, bArr[i2 + 7] & 255);
        } else if (b2 != 125) {
            if (b2 != 127) {
                switch (b2) {
                    case 4:
                        int i27 = bArr[i2 + 2] & 255;
                        byte b5 = bArr[i2 + 3];
                        byte b6 = bArr[i2 + 4];
                        int i28 = bArr[i2 + 5] & 255;
                        int i29 = bArr[i2 + 6] & 255;
                        st.z0(31, (i27 >> 6) & 3);
                        st.z0(32, (i27 >> 0) & 15);
                        st.z0(33, (((i28 << 8) & 65280) | (i29 & 255)) & 65535);
                        break;
                    case 5:
                        int i30 = bArr[i2 + 3] & 255;
                        int i31 = bArr[i2 + 4] & 255;
                        byte b7 = bArr[i2 + 5];
                        byte b8 = bArr[i2 + 6];
                        int i32 = bArr[i2 + 7] & 255;
                        int i33 = bArr[i2 + 8] & 255;
                        int i34 = bArr[i2 + 9] & 255;
                        int i35 = bArr[i2 + 10] & 255;
                        int i36 = bArr[i2 + 11] & 255;
                        int i37 = bArr[i2 + 12] & 255;
                        st.z0(34, i30);
                        st.z0(35, (i31 >> 4) & 15);
                        st.z0(36, (i31 >> 0) & 15);
                        st.z0(37, (((i32 << 8) & 65280) | (i33 & 255)) & 65535);
                        st.z0(39, (((i34 << 8) & 65280) | (i35 & 255)) & 65535);
                        st.z0(38, ((i37 & 255) | ((i36 << 8) & 65280)) & 65535);
                        break;
                    case 6:
                        int i38 = i2 + 3;
                        if ((bArr[i38] & DhcpPacket.DHCP_DOMAIN_NAME) == 1) {
                            int i39 = (bArr[i38] >> 4) & 15;
                            if (i39 == 0) {
                                str = new String(bArr, i2 + 4, i3 - 4);
                            } else if (i39 == 1) {
                                try {
                                    str = new String(bArr, i2 + 4, i3 - 4, "UTF-16BE");
                                } catch (UnsupportedEncodingException e2) {
                                    e2.printStackTrace();
                                }
                            } else if (i39 != 2) {
                                str = i39 != 3 ? ProxyProperties.LOCAL_EXCL_LIST : new String(bArr, i2 + 4, i3 - 4);
                            } else {
                                try {
                                    str = new String(bArr, i2 + 4, i3 - 4, "UTF-16LE");
                                } catch (UnsupportedEncodingException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            int i40 = i2 + 2;
                            byte b9 = bArr[i40];
                            if (b9 == 0) {
                                st.y0(40, str);
                            } else if (b9 == 2) {
                                st.y0(41, str);
                            } else if (b9 == 3) {
                                st.y0(42, str);
                            }
                            st.z0(43, bArr[i40]);
                        }
                        break;
                    case 7:
                        st.i(bArr[i2 + 2], bArr[i2 + 3], true, 4600);
                        break;
                    case 8:
                        int i41 = bArr[i2 + 2] & 255;
                        int i42 = i2 + 3;
                        int i43 = bArr[i42] & 255;
                        int i44 = bArr[i42] & 255;
                        int i45 = i2 + 4;
                        int i46 = bArr[i45] & 255;
                        if (i41 == 0 && i43 == 0 && i44 == 0 && i46 == 0) {
                            u0.d.C2(0);
                        } else if ((l0.c0.f13057g != i41 || l0.c0.f13058h != i43 || l0.c0.f13059i != i44 || l0.c0.f13060j != i46) && u0.b.f17342o == 0) {
                            u0.d.C2(1);
                            l0.c0.f13061k = 4;
                            l0.b0.b(l0.c0.f13062l);
                        }
                        l0.c0.f13057g = i41;
                        l0.c0.f13058h = i43;
                        l0.c0.f13059i = i44;
                        l0.c0.f13060j = i46;
                        u0.d.D2(l0.c0.E0(bArr[i42] & 255));
                        u0.d.E2(l0.c0.E0(bArr[i45] & 255));
                        u0.d.F2(l0.c0.E0(bArr[i45] & 255));
                        u0.d.G2(l0.c0.E0(bArr[i2 + 5] & 255));
                        u0.d.R2(l0.c0.E0(bArr[i2 + 6] & 255));
                        int i47 = i2 + 7;
                        u0.d.S2(l0.c0.E0(bArr[i47] & 255));
                        u0.d.T2(l0.c0.E0(bArr[i47] & 255));
                        u0.d.U2(l0.c0.E0(bArr[i2 + 8] & 255));
                        break;
                    case 9:
                        int i48 = i2 + 2;
                        st.z0(65, (bArr[i48] >> 7) & 1);
                        st.z0(66, (bArr[i48] >> 4) & 7);
                        st.z0(67, (bArr[i48] >> 2) & 3);
                        st.z0(68, (bArr[i48] >> 0) & 3);
                        int i49 = i2 + 3;
                        st.z0(69, (bArr[i49] >> 7) & 1);
                        st.z0(70, (bArr[i49] >> 6) & 1);
                        st.z0(71, (bArr[i49] >> 5) & 1);
                        st.z0(72, (bArr[i49] >> 4) & 1);
                        st.z0(73, (bArr[i49] >> 2) & 3);
                        st.z0(74, (bArr[i49] >> 0) & 3);
                        int i50 = i2 + 4;
                        st.z0(75, (bArr[i50] >> 7) & 1);
                        st.z0(76, (bArr[i50] >> 6) & 1);
                        st.z0(77, (bArr[i50] >> 5) & 1);
                        st.z0(78, (bArr[i50] >> 4) & 1);
                        st.z0(79, (bArr[i50] >> 3) & 1);
                        st.z0(80, (bArr[i50] >> 2) & 1);
                        st.z0(81, (bArr[i50] >> 0) & 3);
                        int i51 = i2 + 5;
                        st.z0(82, (bArr[i51] >> 6) & 3);
                        st.z0(83, (bArr[i51] >> 3) & 7);
                        st.z0(84, (bArr[i51] >> 0) & 7);
                        st.z0(85, (bArr[i2 + 6] >> 0) & 255);
                        st.z0(86, (bArr[i2 + 7] >> 0) & 255);
                        st.z0(87, (bArr[i2 + 8] >> 0) & 255);
                        int i52 = i2 + 9;
                        st.z0(88, (bArr[i52] >> 7) & 1);
                        st.z0(89, (bArr[i52] >> 6) & 1);
                        st.z0(90, (bArr[i52] >> 4) & 3);
                        st.z0(91, (bArr[i52] >> 3) & 1);
                        st.z0(92, (bArr[i52] >> 1) & 3);
                        break;
                    default:
                        switch (b2) {
                            case 11:
                                int i53 = bArr[i2 + 2] & 255;
                                int i54 = bArr[i2 + 3] & 255;
                                int i55 = bArr[i2 + 4] & 255;
                                int i56 = bArr[i2 + 5] & 255;
                                int i57 = bArr[i2 + 6] & 255;
                                int i58 = bArr[i2 + 7] & 255;
                                int i59 = bArr[i2 + 8] & 255;
                                int i60 = bArr[i2 + 9] & 255;
                                int i61 = bArr[i2 + 10] & 255;
                                int i62 = bArr[i2 + 11] & 255;
                                int i63 = bArr[i2 + 12] & 255;
                                int i64 = bArr[i2 + 13] & 255;
                                int i65 = bArr[i2 + 14] & 255;
                                int i66 = bArr[i2 + 15] & 255;
                                int i67 = bArr[i2 + 16] & 255;
                                int i68 = bArr[i2 + 17] & 255;
                                st.z0(7, (((i53 << 8) & 65280) | (i54 & 255)) & 65535);
                                st.z0(8, (((i55 << 8) & 65280) | (i56 & 255)) & 65535);
                                st.z0(9, (((i57 << 8) & 65280) | (i58 & 255)) & 65535);
                                st.z0(10, (((i59 << 8) & 65280) | (i60 & 255)) & 65535);
                                st.z0(11, (((i61 << 8) & 65280) | (i62 & 255)) & 65535);
                                st.z0(12, (((i63 << 8) & 65280) | (i64 & 255)) & 65535);
                                st.z0(13, (((i65 << 8) & 65280) | (i66 & 255)) & 65535);
                                st.z0(14, (((i67 << 8) & 65280) | (i68 & 255)) & 65535);
                                break;
                            case 12:
                                int i69 = bArr[i2 + 2] & 255;
                                int i70 = bArr[i2 + 3] & 255;
                                int i71 = bArr[i2 + 4] & 255;
                                int i72 = bArr[i2 + 5] & 255;
                                int i73 = bArr[i2 + 6] & 255;
                                int i74 = bArr[i2 + 7] & 255;
                                int i75 = bArr[i2 + 8] & 255;
                                int i76 = bArr[i2 + 9] & 255;
                                int i77 = bArr[i2 + 10] & 255;
                                int i78 = bArr[i2 + 11] & 255;
                                int i79 = bArr[i2 + 12] & 255;
                                int i80 = bArr[i2 + 13] & 255;
                                int i81 = bArr[i2 + 14] & 255;
                                int i82 = bArr[i2 + 15] & 255;
                                int i83 = bArr[i2 + 16] & 255;
                                int i84 = bArr[i2 + 17] & 255;
                                int i85 = bArr[i2 + 18] & 255;
                                int i86 = bArr[i2 + 19] & 255;
                                int i87 = bArr[i2 + 20] & 255;
                                int i88 = bArr[i2 + 21] & 255;
                                int i89 = bArr[i2 + 22] & 255;
                                int i90 = bArr[i2 + 23] & 255;
                                int i91 = bArr[i2 + 24] & 255;
                                int i92 = bArr[i2 + 25] & 255;
                                int i93 = bArr[i2 + 26] & 255;
                                int i94 = bArr[i2 + 27] & 255;
                                int i95 = bArr[i2 + 28] & 255;
                                int i96 = bArr[i2 + 29] & 255;
                                int i97 = bArr[i2 + 30] & 255;
                                int i98 = bArr[i2 + 31] & 255;
                                st.z0(29, (((i69 << 8) & 65280) | (i70 & 255)) & 65535);
                                st.z0(28, (((i71 << 8) & 65280) | (i72 & 255)) & 65535);
                                st.z0(27, (((i73 << 8) & 65280) | (i74 & 255)) & 65535);
                                st.z0(26, ((i76 & 255) | ((i75 << 8) & 65280)) & 65535);
                                st.z0(25, (((i77 << 8) & 65280) | (i78 & 255)) & 65535);
                                st.z0(24, (((i79 << 8) & 65280) | (i80 & 255)) & 65535);
                                st.z0(23, (((i81 << 8) & 65280) | (i82 & 255)) & 65535);
                                st.z0(22, (((i83 << 8) & 65280) | (i84 & 255)) & 65535);
                                st.z0(21, (((i85 << 8) & 65280) | (i86 & 255)) & 65535);
                                st.z0(20, (((i87 << 8) & 65280) | (i88 & 255)) & 65535);
                                st.z0(19, (((i89 << 8) & 65280) | (i90 & 255)) & 65535);
                                st.z0(18, (((i91 << 8) & 65280) | (i92 & 255)) & 65535);
                                st.z0(17, (((i93 << 8) & 65280) | (i94 & 255)) & 65535);
                                st.z0(16, (((i95 << 8) & 65280) | (i96 & 255)) & 65535);
                                st.z0(15, (((i97 << 8) & 65280) | (i98 & 255)) & 65535);
                                break;
                            case 13:
                                int i99 = i2 + 2;
                                st.z0(93, (bArr[i99] >> 7) & 1);
                                st.z0(94, (bArr[i99] >> 6) & 1);
                                st.z0(95, (bArr[i99] >> 3) & 7);
                                st.z0(96, (bArr[i99] >> 2) & 1);
                                st.z0(97, (bArr[i99] >> 1) & 1);
                                st.z0(98, (bArr[i99] >> 0) & 1);
                                int i100 = i2 + 3;
                                st.z0(99, (bArr[i100] >> 6) & 3);
                                st.z0(100, (bArr[i100] >> 5) & 1);
                                st.z0(101, (bArr[i100] >> 3) & 3);
                                st.z0(102, (bArr[i100] >> 1) & 3);
                                int i101 = i2 + 4;
                                st.z0(103, (bArr[i101] >> 7) & 1);
                                st.z0(104, (bArr[i101] >> 5) & 3);
                                st.z0(105, (bArr[i101] >> 3) & 3);
                                st.z0(106, (bArr[i101] >> 2) & 1);
                                st.z0(107, (bArr[i101] >> 1) & 1);
                                return;
                            case 14:
                                int i102 = i2 + 2;
                                st.z0(108, (bArr[i102] >> 6) & 3);
                                st.z0(109, (bArr[i102] >> 4) & 3);
                                st.z0(110, (bArr[i102] >> 3) & 1);
                                int i103 = i2 + 3;
                                st.z0(111, (bArr[i103] >> 7) & 1);
                                st.z0(112, (bArr[i103] >> 6) & 1);
                                st.z0(113, (bArr[i103] >> 5) & 1);
                                st.z0(114, (bArr[i103] >> 4) & 1);
                                int i104 = i2 + 4;
                                st.z0(115, (bArr[i104] >> 6) & 3);
                                st.z0(116, (bArr[i104] >> 3) & 7);
                                return;
                            default:
                                return;
                        }
                        break;
                }
            } else {
                st.M(new String(bArr, i2 + 2, i3 - 2));
            }
        } else if ((bArr[i2 + 2] & 255) == 1) {
            int i105 = i2 + 3;
            l0.c0.a((bArr[i105] >> 3) & 1, (bArr[i105] >> 4) & 1, 0);
            o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i105] & 255}, null, null);
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f8335b.j();
        st.r0(this.f8351r);
        u0.c.f17381m.d(this.f8356w);
        l0.b0.p0(this.f8357x);
        st.p0(this.f8354u);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 178) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 132, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 130, 1, iArr[0]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 131, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 != 8) {
            return;
        }
        int i3 = iArr[0];
        if (i3 != 255) {
            switch (i3) {
                case 1:
                    e3(iArr[1]);
                    break;
                case 2:
                    c3(iArr[1]);
                    break;
                case 3:
                    d3(iArr[1]);
                    break;
                case 4:
                    g3(iArr[1]);
                    break;
                case 5:
                    f3(iArr[1]);
                    break;
                case 6:
                    b3(iArr[1]);
                    break;
                case 7:
                    a3(iArr[1]);
                    break;
            }
            return;
        }
        int i4 = iArr[1];
        if (i4 != 1) {
            if (i4 == 2) {
                f3(10000);
                H = pt.f9203g[162];
                int iB = this.f8335b.b(10, 0);
                int i5 = H;
                if (iB != i5) {
                    this.f8335b.g(10, i5);
                }
                st.z0(176, H);
                return;
            }
            if (i4 != 3) {
                return;
            }
            a3(10000);
            I = pt.f9203g[162];
            int iB2 = this.f8335b.b(11, 0);
            int i6 = I;
            if (iB2 != i6) {
                this.f8335b.g(11, i6);
            }
            st.z0(177, I);
            return;
        }
        c3(6);
        d3(10000);
        F = pt.f9203g[162];
        int iB3 = this.f8335b.b(8, 0);
        int i7 = F;
        if (iB3 != i7) {
            this.f8335b.g(8, i7);
        }
        st.z0(174, F);
        Time time = new Time(Time.getCurrentTimezone());
        time.setToNow();
        G = (((byte) time.monthDay) & 255) | ((((byte) (time.year + DrmManagerClient.ERROR_UNKNOWN)) << 16) & Spanned.SPAN_PRIORITY) | ((((byte) (time.month + 1)) << 8) & 65280);
        int iB4 = this.f8335b.b(9, 0);
        int i8 = G;
        if (iB4 != i8) {
            this.f8335b.g(9, i8);
        }
        st.z0(175, G);
    }

    public final void a3(int i2) {
        E = i2;
        st.z0(166, i2);
        int iB = this.f8335b.b(7, 1000);
        int i3 = E;
        if (iB != i3) {
            this.f8335b.g(7, i3);
        }
    }

    public final void b3(int i2) {
        D = i2;
        st.z0(169, i2);
        int iB = this.f8335b.b(6, 0);
        int i3 = D;
        if (iB != i3) {
            this.f8335b.g(6, i3);
        }
    }

    public final void c3(int i2) {
        f8334z = i2;
        st.z0(164, i2);
        int iB = this.f8335b.b(2, 1);
        int i3 = f8334z;
        if (iB != i3) {
            this.f8335b.g(2, i3);
        }
    }

    public final void d3(int i2) {
        A = i2;
        st.z0(163, i2);
        int iB = this.f8335b.b(3, 1000);
        int i3 = A;
        if (iB != i3) {
            this.f8335b.g(3, i3);
        }
    }

    public final void e3(int i2) {
        f8333y = i2;
        st.z0(167, i2);
        int iB = this.f8335b.b(1, 0);
        int i3 = f8333y;
        if (iB != i3) {
            this.f8335b.g(1, i3);
        }
    }

    public final void f3(int i2) {
        C = i2;
        st.z0(165, i2);
        int iB = this.f8335b.b(5, 1000);
        int i3 = C;
        if (iB != i3) {
            this.f8335b.g(5, i3);
        }
    }

    public final void g3(int i2) {
        B = i2;
        st.z0(168, i2);
        int iB = this.f8335b.b(4, 0);
        int i3 = B;
        if (iB != i3) {
            this.f8335b.g(4, i3);
        }
    }

    public final boolean h3(int i2, int i3, int i4) {
        int i5 = (i2 >> 16) & 255;
        int i6 = (i2 >> 8) & 255;
        int i7 = i2 & 255;
        int i8 = (i3 >> 16) & 255;
        int i9 = (i3 >> 8) & 255;
        int i10 = i3 & 255;
        if (i8 > i5) {
            int i11 = i9 + ((i8 - i5) * 12);
            int i12 = i6 + i4;
            if (i11 > i12) {
                return true;
            }
            return i11 == i12 && i10 > i7;
        }
        if (i8 != i5) {
            return false;
        }
        int i13 = i6 + i4;
        if (i9 > i13) {
            return true;
        }
        return i9 == i13 && i10 > i7;
    }
}
