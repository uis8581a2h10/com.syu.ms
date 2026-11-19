package k0;

import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import app.App;
import java.io.UnsupportedEncodingException;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class a3 extends nt {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f3126g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f3127h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f3128i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f3129j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f3130k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f3131l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f3132m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f3133n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f3134o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f3135p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f3136q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f3137r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f3138s = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3139b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3142e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3140c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f3141d = {new int[]{7, 29}, new int[]{17, 2}, new int[]{18, 4}, new int[]{19, 3}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 12}, new int[]{10, 26}, new int[]{23, 3}, new int[]{24, 4}, new int[]{129, 7}, new int[]{130, 8}, new int[]{80, 18}, new int[]{33, 5}, new int[]{34, 11}, new int[]{35, 18}, new int[]{8, 6}, new int[]{48, 18}, new int[]{2, 9}, new int[]{145, 40}, new int[]{146, 41}, new int[]{147, 42}, new int[]{148, 43}, new int[]{149, 44}, new int[]{150, 45}, new int[]{151, 3}, new int[]{152, 4}, new int[]{153, 21}, new int[]{154, 14}, new int[]{155, 5}, new int[]{156, 3}, new int[]{157, 4}, new int[]{158, 55}, new int[]{159, 1}, new int[]{160, 2}, new int[]{161, 54}, new int[]{162, 29}, new int[]{163, 6}, new int[]{164, 12}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f3143f = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a3.this.c3(u0.b.N3);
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
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8838o = 0;
        u0.c.f17392x.a(this.f3143f, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        String str;
        byte b2 = bArr[i2];
        int i4 = 7;
        if (b2 == 32) {
            int i5 = i2 + 2;
            int i6 = bArr[i5] & 255;
            int i7 = i2 + 3;
            int i8 = bArr[i7] & 255;
            if (i6 == 32 && i8 == 1) {
                pt.f9201f[115].s(115, new int[]{1}, null, null);
            }
            if (pt.a()) {
                byte b3 = bArr[i5];
                byte b4 = bArr[i7];
                this.f3140c = b3 & 255;
                int i9 = 0;
                while (true) {
                    iArr = this.f3141d;
                    if (i9 >= iArr.length) {
                        break;
                    }
                    int i10 = this.f3140c;
                    if (i10 == iArr[i9][0]) {
                        if (i10 == 0) {
                            break;
                        }
                        this.f3139b = i9;
                        break;
                    }
                    i9++;
                }
                int i11 = this.f3140c;
                if (i11 == 35 || i11 == 48 || i11 == 80) {
                    if ((b4 & 255) == 1) {
                        int i12 = h0.c.E;
                        if (i12 != 3 && i12 != 5) {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                            return;
                        } else {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        }
                    }
                    return;
                }
                if (i11 == 129) {
                    if ((b4 & 255) != 0) {
                        l0.b0.l0(7, 0);
                        l0.b0.l0(7, 1);
                        return;
                    }
                    return;
                }
                if (i11 == 130) {
                    if ((b4 & 255) != 0) {
                        l0.b0.l0(8, 0);
                        l0.b0.l0(8, 1);
                        return;
                    }
                    return;
                }
                int i13 = b4 & 255;
                if (i13 == 1) {
                    if (i9 < iArr.length) {
                        l0.b0.l0(iArr[i9][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i13 == 0) {
                        int i14 = this.f3139b;
                        if (i14 < iArr.length && i14 != 255) {
                            l0.b0.l0(iArr[i14][1], 1);
                        }
                        this.f3139b = 255;
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 == 33) {
            byte b5 = bArr[i2 + 2];
            st.z0(10, (b5 >> 7) & 1);
            st.z0(11, (b5 >> 6) & 1);
            int[] iArr2 = new int[1];
            iArr2[0] = (b5 & 32) == 0 ? 0 : 1;
            st.z0(12, iArr2);
            st.z0(13, (b5 >> 3) & 1);
            st.z0(14, (b5 >> 2) & 1);
            st.z0(16, (b5 >> 0) & 1);
            byte b6 = bArr[i2 + 3];
            st.z0(18, (b6 >> 7) & 1);
            st.z0(19, (b6 >> 6) & 1);
            st.z0(20, (b6 >> 5) & 1);
            int[] iArr3 = new int[1];
            iArr3[0] = (b6 & 224) == 0 ? 0 : 1;
            st.z0(49, iArr3);
            int i15 = b6 & DhcpPacket.DHCP_DOMAIN_NAME;
            if (i15 > 9) {
                i15 = 9;
            }
            st.z0(21, i15);
            int i16 = i2 + 4;
            byte b7 = bArr[i16];
            int i17 = i2 + 5;
            byte b8 = bArr[i17];
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                b7 = bArr[i17];
                b8 = bArr[i16];
            }
            int i18 = i2 + 6;
            if ((bArr[i18] & 2) == 0) {
                if (b7 == -1) {
                    st.z0(27, -3);
                } else if (b7 != 0) {
                    st.z0(27, (b7 & 255) * 5);
                } else {
                    st.z0(27, -2);
                }
            }
            if ((bArr[i18] & 2) == 0) {
                if (b8 == -1) {
                    st.z0(28, -3);
                } else if (b8 != 0) {
                    st.z0(28, (b8 & 255) * 5);
                } else {
                    st.z0(28, -2);
                }
            }
            byte b9 = bArr[i18];
            st.z0(65, (b9 >> 7) & 1);
            st.z0(53, (b9 >> 3) & 1);
            st.z0(37, (b9 >> 0) & 1);
            int i19 = (bArr[i2 + 8] >> 6) & 3;
            st.z0(52, i19 <= 2 ? i19 : 2);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, 5450);
            return;
        }
        if (b2 == 56) {
            byte b10 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b10 >> 6) & 1);
                st.z0(2, (b10 >> 7) & 1);
            } else {
                st.z0(1, (b10 >> 7) & 1);
                st.z0(2, (b10 >> 6) & 1);
            }
            st.z0(3, (b10 >> 5) & 1);
            st.z0(4, (b10 >> 4) & 1);
            st.z0(5, (b10 >> 3) & 1);
            st.z0(0, (b10 >> 1) & 1);
            st.z0(107, (bArr[i2 + 3] >> 7) & 1);
            byte b11 = bArr[i2 + 4];
            int i20 = ((b11 & 224) >> 5) & 255;
            if (i20 < 0) {
                i4 = 0;
            } else if (i20 <= 7) {
                i4 = i20;
            }
            st.z0(119, i4);
            st.z0(108, (b11 >> 4) & 1);
            st.z0(117, (b11 >> 3) & 1);
            byte b12 = bArr[i2 + 5];
            st.z0(113, ((b12 & 192) >> 6) & 255);
            st.z0(110, ((b12 & 48) >> 4) & 255);
            st.z0(112, (b12 >> 3) & 1);
            st.z0(152, ((b12 & 6) >> 1) & 255);
            st.z0(131, (b12 >> 0) & 1);
            byte b13 = bArr[i2 + 6];
            st.z0(153, (b13 >> 7) & 1);
            st.z0(151, (b13 >> 6) & 1);
            st.z0(129, (b13 >> 5) & 1);
            st.z0(111, (b13 >> 4) & 1);
            st.z0(215, (b13 >> 0) & 15);
            return;
        }
        if (b2 == 58) {
            int i21 = i2 + 3;
            st.z0(114, bArr[i21] & 255);
            int i22 = bArr[i21] & 255;
            if (i22 == 253) {
                f3138s = -1;
            }
            int i23 = i2 + 2;
            int i24 = bArr[i23] & 255;
            st.z0(140, bArr[i23] & 255);
            if (i22 == 252) {
                if (f3138s != i24) {
                    f3138s = i24;
                    if (i24 > 0) {
                        for (int i25 = 0; i25 < f3138s; i25++) {
                            if (g3()) {
                                try {
                                    z.k.s(227, -121, 2, (byte) i25, 0);
                                    Thread.sleep(100L);
                                } catch (InterruptedException unused) {
                                }
                            } else {
                                z.k.s(227, -121, 2, (byte) i25, 1);
                                Thread.sleep(100L);
                            }
                        }
                    }
                }
                f3138s = -1;
            }
            try {
                str = new String(bArr, i2 + 4, i3 - 4, "Windows-936");
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
                str = ProxyProperties.LOCAL_EXCL_LIST;
            }
            st.C0(165, str, this.f3142e);
            this.f3142e = str;
            return;
        }
        if (b2 == 61) {
            int i26 = bArr[i2 + 2] & 255;
            f3132m = i26;
            st.z0(146, i26);
            int i27 = bArr[i2 + 3] & 255;
            f3133n = i27;
            st.z0(147, i27);
            int i28 = bArr[i2 + 4] & 255;
            f3134o = i28;
            st.z0(148, i28);
            int i29 = bArr[i2 + 5] & 255;
            f3135p = i29;
            st.z0(149, i29);
            int i30 = bArr[i2 + 6] & 255;
            f3136q = i30;
            st.z0(150, i30);
            int i31 = bArr[i2 + 7] & 255;
            f3137r = i31;
            st.z0(117, i31);
            int i32 = bArr[i2 + 8] & 255;
            f3126g = i32;
            st.z0(120, i32);
            int i33 = bArr[i2 + 9] & 255;
            f3127h = i33;
            st.z0(121, i33);
            int i34 = bArr[i2 + 10] & 255;
            f3128i = i34;
            st.z0(122, i34);
            int i35 = bArr[i2 + 11] & 255;
            f3129j = i35;
            st.z0(123, i35);
            int i36 = bArr[i2 + 12] & 255;
            f3130k = i36;
            st.z0(124, i36);
            int i37 = bArr[i2 + 13] & 255;
            f3131l = i37;
            st.z0(125, i37);
            return;
        }
        switch (b2) {
            case 50:
                if (pt.a()) {
                    u0.d.R2(a3(bArr[i2 + 3] & 255));
                    int i38 = i2 + 4;
                    u0.d.S2(a3(bArr[i38] & 255));
                    u0.d.T2(a3(bArr[i38] & 255));
                    u0.d.U2(a3(bArr[i2 + 5] & 255));
                    int i39 = i2 + 6;
                    int i40 = bArr[i39] & 255;
                    int i41 = i2 + 7;
                    int i42 = bArr[i41] & 255;
                    int i43 = bArr[i41] & 255;
                    int i44 = i2 + 8;
                    int i45 = bArr[i44] & 255;
                    if (u0.b.f17342o == 0) {
                        if (l0.c0.f13057g != i40 || l0.c0.f13058h != i42 || l0.c0.f13059i != i43 || l0.c0.f13060j != i45) {
                            if (i40 < 5 || i42 < 5 || i43 < 5 || i45 < 5) {
                                u0.d.C2(1);
                            } else if (u0.b.f17345p == 1) {
                                l0.c0.f13061k = 2;
                                l0.b0.b(l0.c0.f13062l);
                            }
                        }
                        l0.c0.f13057g = i40;
                        l0.c0.f13058h = i42;
                        l0.c0.f13059i = i43;
                        l0.c0.f13060j = i45;
                    }
                    u0.d.D2(a3(bArr[i39] & 255));
                    u0.d.E2(a3(bArr[i41] & 255));
                    u0.d.F2(a3(bArr[i41] & 255));
                    u0.d.G2(a3(bArr[i44] & 255));
                }
                break;
            case 51:
                int i46 = ((bArr[i2 + 8] & 255) << 16) | ((bArr[i2 + 9] & 255) << 8) | (bArr[i2 + 10] & 255);
                st.z0(102, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                st.z0(103, (bArr[i2 + 5] & 255) | ((bArr[i2 + 4] & 255) << 8));
                st.z0(98, i46);
                break;
            case 52:
                st.z0(104, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                st.z0(99, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                st.z0(100, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] & 255) << 8));
                break;
            case 53:
                st.z0(101, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                st.z0(105, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                st.z0(106, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] & 255) << 8));
                break;
            case 54:
                if (pt.a()) {
                    byte b14 = bArr[i2 + 2];
                    int i47 = b14 & 128;
                    int i48 = b14 & 127;
                    u0.d.A3(i47 != 0 ? 1000 - (i48 * 10) : (i48 * 10) + 1000);
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17392x.d(this.f3143f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 216) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    /* JADX WARN: Code duplicated, block: B:261:0x0361  */
    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        int i3;
        if (i2 >= 256) {
            switch (i2) {
                case 256:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        e3(2, iArr[0]);
                        break;
                    }
                    break;
                case 257:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        e3(3, iArr[0]);
                        break;
                    }
                    break;
                case 258:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        e3(1, iArr[0]);
                        break;
                    }
                    break;
                case 259:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        e3(5, iArr[0]);
                        break;
                    }
                    break;
                case 260:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        e3(6, iArr[0]);
                        break;
                    }
                    break;
                case 261:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        e3(7, iArr[0]);
                        break;
                    }
                    break;
                case 262:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        e3(7, iArr[0]);
                        break;
                    }
                    break;
                case 263:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        e3(6, iArr[0]);
                        break;
                    }
                    break;
                case 264:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        e3(8, iArr[0]);
                        break;
                    }
                    break;
                case 265:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        iArr[0] = iArr[0] + 1;
                        e3(10, iArr[0]);
                        break;
                    }
                    break;
                case 266:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        iArr[0] = iArr[0] + 1;
                        e3(4, iArr[0]);
                        break;
                    }
                    break;
                case 267:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        iArr[0] = iArr[0] + 1;
                        e3(5, iArr[0]);
                        break;
                    }
                    break;
                case 268:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] < 0) {
                            iArr[0] = 0;
                        }
                        if (iArr[0] > 2) {
                            iArr[0] = 2;
                        }
                        e3(9, iArr[0]);
                        break;
                    }
                    break;
                case i.a.Theme_findOnPageNextDrawable /* 269 */:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] != 0) {
                            iArr[0] = 1;
                        }
                        e3(11, iArr[0]);
                        break;
                    }
                    break;
            }
        }
        if (i2 == 0) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] != 0) {
                iArr[0] = 1;
            }
            f3(2, iArr[0]);
        }
        if (i2 == 1) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] != 0) {
                iArr[0] = 1;
            }
            f3(1, iArr[0]);
            return;
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] != 0) {
                iArr[0] = 1;
            }
            f3(5, iArr[0]);
            return;
        }
        if (i2 == 3) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] != 0) {
                iArr[0] = 1;
            }
            f3(15, iArr[0]);
            return;
        }
        if (i2 == 4) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] != 0) {
                iArr[0] = 1;
            }
            f3(8, iArr[0]);
            return;
        }
        if (i2 == 5) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            f3(6, iArr[0]);
            return;
        }
        if (i2 == 7) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            f3(7, iArr[0]);
            return;
        }
        if (i2 == 8) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            f3(4, iArr[0]);
            return;
        }
        if (i2 == 24) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] == 1) {
                i3 = 0;
            } else if (iArr[0] == 2) {
                i3 = 65;
            } else if (iArr[0] == 3) {
                i3 = 34;
            } else {
                i3 = 0;
            }
            z.k.s(227, -126, 6, 0, 0, 0, (byte) i3, 0, 0);
            return;
        }
        if (i2 == 25) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            f3126g = iArr[0];
            h3();
            return;
        }
        if (i2 == 35) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            f3131l = iArr[0];
            h3();
            return;
        }
        if (i2 == 36) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            f3132m = iArr[0];
            b3();
            return;
        }
        switch (i2) {
            case 13:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    f3(16, iArr[0]);
                    break;
                }
                break;
            case 15:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    f3(14, iArr[0]);
                    break;
                }
                break;
            case 20:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    f3(13, iArr[0]);
                    break;
                }
                break;
            case 27:
                if (iArr != null && iArr.length > 0) {
                    f3127h = iArr[0];
                    h3();
                    break;
                }
                break;
            case 29:
                if (iArr != null && iArr.length > 0) {
                    f3128i = iArr[0];
                    h3();
                    break;
                }
                break;
            case 31:
                if (iArr != null && iArr.length > 0) {
                    f3129j = iArr[0];
                    h3();
                    break;
                }
                break;
            case 33:
                if (iArr != null && iArr.length > 0) {
                    f3130k = iArr[0];
                    h3();
                    break;
                }
                break;
            case 38:
                if (iArr != null && iArr.length > 0) {
                    f3133n = iArr[0];
                    b3();
                    break;
                }
                break;
            case 40:
                if (iArr != null && iArr.length > 0) {
                    f3134o = iArr[0];
                    b3();
                    break;
                }
                break;
            case 42:
                if (iArr != null && iArr.length > 0) {
                    f3135p = iArr[0];
                    b3();
                    break;
                }
                break;
            case 44:
                if (iArr != null && iArr.length > 0) {
                    f3136q = iArr[0];
                    b3();
                    break;
                }
                break;
            case 67:
                z.k.s(227, -128, 2, iArr[0], iArr[1]);
                break;
            default:
                switch (i2) {
                    case 46:
                        if (iArr != null && iArr.length > 0) {
                            f3137r = iArr[0];
                            b3();
                            break;
                        }
                        break;
                    case 47:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            f3(12, iArr[0]);
                            break;
                        }
                        break;
                    case 48:
                        if (iArr != null && iArr.length > 0) {
                            if (!g3()) {
                                z.k.s(227, -121, 2, (byte) iArr[0], 1);
                            } else {
                                z.k.s(227, -121, 2, (byte) iArr[0], 0);
                            }
                            break;
                        }
                        break;
                    case 49:
                        if (iArr != null && iArr.length > 0) {
                            z.k.s(227, -126, 6, 0, 0, 0, (byte) iArr[0], 0, 0);
                            break;
                        }
                        break;
                    case 50:
                        if (iArr != null && iArr.length > 0) {
                            z.k.s(227, -119, 7, (byte) (iArr[0] == 0 ? 160 : iArr[0] == 1 ? 96 : 0), 0, 0, 0, 0, 0, 0);
                            break;
                        }
                        break;
                    case 51:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] < 0) {
                                iArr[0] = 0;
                            } else if (iArr[0] > 2) {
                                iArr[0] = 2;
                            }
                            f3(10, iArr[0]);
                            break;
                        }
                        break;
                    case 52:
                        if (iArr != null && iArr.length > 0) {
                            iArr[0] = iArr[0] + 1;
                            if (iArr[0] < 1) {
                                iArr[0] = 1;
                            } else if (iArr[0] > 4) {
                                iArr[0] = 4;
                            }
                            f3(9, iArr[0]);
                            break;
                        }
                        break;
                    case 53:
                        if (iArr != null && iArr.length > 0) {
                            z.k.s(227, -112, 4, (byte) iArr[0], 0, 0, 0);
                            break;
                        }
                        break;
                }
                break;
        }
    }

    public final int a3(int i2) {
        return i2 * 2;
    }

    public final void b3() {
        z.k.s(227, -119, 7, 80, (byte) f3132m, (byte) f3133n, (byte) f3134o, (byte) f3135p, (byte) f3136q, (byte) f3137r);
    }

    public final void c3(int i2) {
        z.k.s(227, -128, 2, 11, (byte) i2);
    }

    public final void e3(int i2, int i3) {
        z.k.s(227, -118, 2, (byte) i2, (byte) i3);
    }

    public final void f3(int i2, int i3) {
        z.k.s(227, -128, 2, (byte) i2, (byte) i3);
    }

    public final boolean g3() {
        Locale locale = App.c().getResources().getConfiguration().locale;
        return locale.getCountry().equals("CN") || locale.getCountry().equals("TW");
    }

    public final void h3() {
        z.k.s(227, -119, 7, -112, (byte) f3126g, (byte) f3127h, (byte) f3128i, (byte) f3129j, (byte) f3130k, (byte) f3131l);
    }
}
