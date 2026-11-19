package k0;

import android.content.Intent;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class co extends nt {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f4172i = 255;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4174c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4175d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{6, 13}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{21, 6}, new int[]{22, 29}, new int[]{135, 0}, new int[]{33, 40}, new int[]{34, 41}, new int[]{35, 42}, new int[]{36, 43}, new int[]{37, 44}, new int[]{38, 45}, new int[]{39, 21}, new int[]{40, 22}, new int[]{41, 53}, new int[]{43, 64}, new int[]{46, 39}, new int[]{48, 54}, new int[]{49, 11}, new int[]{50, 37}, new int[]{51, 65}, new int[]{67, 32}, new int[]{68, 33}, new int[]{70, 58}, new int[]{71, 55}, new int[]{73, 72}, new int[]{74, 71}, new int[]{78, 5}, new int[]{79, 62}, new int[]{80, 32}, new int[]{81, 35}, new int[]{82, 34}, new int[]{83, 33}, new int[]{84, 25}, new int[]{87, 1}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4176e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f4177f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f4178g = {34, 204};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4179h = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = co.f4172i;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13 && i3 != 11 && i3 != 5) {
                    z.k.s(227, 143, 2, 4, 0);
                }
                co.f4172i = u0.b.D;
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
        otVar.f8832i = 1;
        otVar.f8835l = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        u0.c.f17369a.a(this.f4177f, 1);
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == -109) {
            st.z0(140, bArr[i2 + 2] & 255);
            st.z0(141, bArr[i2 + 3]);
            st.z0(142, bArr[i2 + 4]);
            st.z0(143, bArr[i2 + 5]);
            st.z0(144, bArr[i2 + 6]);
            st.z0(145, bArr[i2 + 7] & 255);
            st.z0(146, bArr[i2 + 8] & 255);
            st.z0(147, bArr[i2 + 9]);
            st.z0(148, bArr[i2 + 10] & 255);
        }
        if (b2 == 41) {
            int i8 = i2 + 3;
            int i9 = i2 + 2;
            if ((((bArr[i8] << 8) & 65280) | (bArr[i9] & 255)) == 32768) {
                st.i(0, 0, true, 5696);
                return;
            } else {
                st.i(bArr[i9], bArr[i8], true, 5696);
                return;
            }
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 85) {
            int i10 = i2 + 2;
            int i11 = bArr[i10] & 255;
            int i12 = i2 + 3;
            int i13 = bArr[i12] & 255;
            int i14 = bArr[i2 + 4] & 255;
            int i15 = bArr[i2 + 6] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i11 = bArr[i12] & 255;
                i13 = bArr[i10] & 255;
            }
            if (i11 == 16) {
                st.z0(27, -2);
            } else if (i11 == 80) {
                st.z0(27, -3);
            } else {
                st.z0(27, i11);
            }
            if (i13 == 16) {
                st.z0(28, -2);
            } else if (i13 == 80) {
                st.z0(28, -3);
            } else {
                st.z0(28, i13);
            }
            switch ((i14 >> 4) & 15) {
                case 0:
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    i7 = 1;
                    break;
                case 1:
                    i7 = 0;
                    i4 = 0;
                    i6 = 0;
                    i5 = 1;
                    break;
                case 2:
                    i7 = 0;
                    i4 = 0;
                    i5 = 1;
                    i6 = i5;
                    break;
                case 3:
                    i7 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 1;
                    break;
                case 4:
                    i7 = 0;
                    i5 = 0;
                    i4 = 1;
                    i6 = 1;
                    break;
                case 5:
                    i7 = 0;
                    i6 = 0;
                    i4 = 1;
                    i5 = 1;
                    break;
                case 6:
                    i7 = 0;
                    i5 = 0;
                    i6 = 0;
                    i4 = 1;
                    break;
                case 7:
                    i7 = 0;
                    i4 = 1;
                    i5 = i4;
                    i6 = i5;
                    break;
                default:
                    i7 = 0;
                    i4 = 0;
                    i5 = i4;
                    i6 = i5;
                    break;
            }
            st.z0(49, i7);
            st.z0(18, i4);
            st.z0(19, i5);
            st.z0(20, i6);
            st.z0(21, (i14 >> 0) & 15);
            st.z0(15, (i15 >> 7) & 1);
            st.z0(16, (i15 >> 6) & 1);
            st.z0(65, (i15 >> 5) & 1);
            st.z0(53, (i15 >> 4) & 1);
            st.z0(12, (i15 >> 3) & 1);
            st.z0(14, (i15 >> 2) & 1);
            st.z0(11, (i15 >> 1) & 1);
            st.z0(13, (i15 >> 0) & 1);
            int i16 = bArr[i2 + 7] & 255;
            int i17 = (i16 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR;
            if (i16 == 0) {
                u0.d.A3(0);
            } else {
                u0.d.A3(i17);
            }
            int i18 = i2 + 8;
            st.z0(72, (bArr[i18] >> 1) & 1);
            st.z0(38, (bArr[i18] >> 0) & 1);
            return;
        }
        if (b2 == 96) {
            int i19 = i2 + 2;
            st.z0(129, bArr[i19] & 7);
            if ((bArr[i19] & 7) != this.f4176e) {
                int i20 = bArr[i19] & 7;
                this.f4176e = i20;
                if (i20 == 1) {
                    b3();
                    return;
                }
                if (i20 == 2) {
                    a3();
                    return;
                } else {
                    if (i20 == 3) {
                        l0.b0.l0(5, 0);
                        l0.b0.l0(5, 1);
                        u0.b.f17306c.c(0);
                        return;
                    }
                    return;
                }
            }
            if ((bArr[i19] & 7) == 2 && u0.b.D != 13) {
                a3();
                return;
            }
            if ((bArr[i19] & 7) == 1 && u0.b.D != 11) {
                b3();
                return;
            }
            if ((bArr[i19] & 7) == 3) {
                int i21 = u0.b.D;
                if (i21 == 13 || i21 == 11) {
                    a3();
                    return;
                }
                return;
            }
            return;
        }
        if (b2 == 104) {
            st.z0(111, (bArr[i2 + 2] & 255) | ((bArr[i2 + 3] << 8) & 65280));
            return;
        }
        if (b2 == 29) {
            int i22 = i2 + 2;
            int i23 = bArr[i22] & 255;
            int i24 = i2 + 3;
            int i25 = bArr[i24] & 255;
            int i26 = i2 + 4;
            int i27 = bArr[i26] & 255;
            int i28 = i2 + 5;
            int i29 = bArr[i28] & 255;
            if (i23 == 0 && i25 == 0 && i27 == 0 && i29 == 0) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i23 || l0.c0.f13058h != i25 || l0.c0.f13059i != i27 || l0.c0.f13060j != i29) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 4;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i23;
            l0.c0.f13058h = i25;
            l0.c0.f13059i = i27;
            l0.c0.f13060j = i29;
            u0.d.D2(l0.c0.v1(bArr[i22] & 255));
            u0.d.E2(l0.c0.v1(bArr[i24] & 255));
            u0.d.F2(l0.c0.v1(bArr[i26] & 255));
            u0.d.G2(l0.c0.v1(bArr[i28] & 255));
            return;
        }
        if (b2 == 30) {
            u0.d.R2(l0.c0.v1(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.v1(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.v1(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.v1(bArr[i2 + 5] & 255));
            return;
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f4174c = b3 & 255;
                int i30 = 0;
                while (true) {
                    iArr = this.f4175d;
                    if (i30 < iArr.length) {
                        int i31 = this.f4174c;
                        if (i31 != iArr[i30][0]) {
                            i30++;
                        } else if (i31 != 0) {
                            this.f4173b = i30;
                        }
                    }
                }
                int i32 = b4 & 255;
                if (i32 != 1) {
                    if (i32 == 0) {
                        int i33 = this.f4173b;
                        if (i33 < iArr.length && i33 != 255) {
                            l0.b0.l0(iArr[i33][1], 1);
                        }
                        this.f4173b = 255;
                    }
                } else if (i30 < iArr.length) {
                    l0.b0.l0(iArr[i30][1], 0);
                }
                break;
            case 33:
                int i34 = i2 + 2;
                st.z0(112, (bArr[i34] >> 7) & 1);
                st.z0(113, (bArr[i34] >> 0) & 7);
                st.z0(114, (bArr[i2 + 4] & 255) | ((bArr[i2 + 3] << 8) & 65280));
                break;
            case 34:
                st.z0(115, (bArr[i2 + 2] >> 0) & 7);
                st.z0(116, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 4] & 255));
                st.z0(117, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255));
                st.z0(118, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
                st.z0(119, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 10] & 255));
                st.z0(120, ((bArr[i2 + 11] << 8) & 65280) | (bArr[i2 + 12] & 255));
                st.z0(121, (bArr[i2 + 14] & 255) | ((bArr[i2 + 13] << 8) & 65280));
                break;
            case 35:
                st.z0(122, bArr[i2 + 2] & 255);
                int i35 = i2 + 3;
                st.z0(123, (bArr[i35] >> 1) & 1);
                st.z0(124, (bArr[i35] >> 0) & 1);
                st.z0(125, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                st.z0(126, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                st.z0(127, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 9] & 255));
                st.z0(128, (bArr[i2 + 11] & 255) | ((bArr[i2 + 10] << 8) & 65280));
                break;
            case 36:
                byte b5 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b5 >> 7) & 1);
                    st.z0(2, (b5 >> 6) & 1);
                } else {
                    st.z0(1, (b5 >> 6) & 1);
                    st.z0(2, (b5 >> 7) & 1);
                }
                st.z0(3, (b5 >> 4) & 1);
                st.z0(4, (b5 >> 5) & 1);
                st.z0(5, (b5 >> 3) & 1);
                break;
            default:
                switch (b2) {
                    case 107:
                        st.z0(108, ((bArr[i2 + 5] << 24) & (-16777216)) | ((bArr[i2 + 4] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 2] & 255));
                        st.z0(109, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 6] & 255));
                        st.z0(110, (bArr[i2 + 8] & 255) | ((bArr[i2 + 9] << 8) & 65280));
                        break;
                    case 108:
                        st.z0(130, bArr[i2 + 2] & 255);
                        st.z0(131, bArr[i2 + 3] & 255);
                        st.z0(132, bArr[i2 + 4] & 255);
                        break;
                    case 109:
                        int i36 = i2 + 2;
                        st.z0(133, (bArr[i36] >> 4) & 1);
                        st.z0(134, (bArr[i36] >> 3) & 1);
                        st.z0(135, (bArr[i36] >> 2) & 1);
                        st.z0(136, (bArr[i36] >> 1) & 1);
                        st.z0(137, (bArr[i36] >> 0) & 1);
                        st.z0(138, bArr[i2 + 3] & 255);
                        st.z0(139, bArr[i2 + 4] & 255);
                        break;
                    case 110:
                        st.z0(99, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 2] & 255));
                        st.z0(100, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 4] & 255));
                        st.z0(101, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 6] & 255));
                        st.z0(102, (255 & bArr[i2 + 8]) | (65280 & (bArr[i2 + 9] << 8)));
                        int i37 = i2 + 10;
                        st.z0(104, (bArr[i37] >> 4) & 15);
                        st.z0(103, (bArr[i37] >> 0) & 15);
                        int i38 = i2 + 11;
                        st.z0(106, (bArr[i38] >> 4) & 15);
                        st.z0(105, (bArr[i38] >> 0) & 15);
                        break;
                    default:
                        switch (b2) {
                            case 112:
                                st.z0(162, bArr[i2 + 2] & 255);
                                st.z0(163, bArr[i2 + 3] & 255);
                                st.z0(164, bArr[i2 + 4] & 255);
                                st.z0(165, bArr[i2 + 5] & 255);
                                st.z0(166, bArr[i2 + 6] & 255);
                                break;
                            case 113:
                                int i39 = i2 + 2;
                                st.z0(167, (bArr[i39] >> 5) & 1);
                                st.z0(168, (bArr[i39] >> 4) & 1);
                                st.z0(169, (bArr[i39] >> 3) & 1);
                                st.z0(170, (bArr[i39] >> 2) & 1);
                                st.z0(171, (bArr[i39] >> 1) & 1);
                                st.z0(172, (bArr[i39] >> 0) & 1);
                                break;
                            case 114:
                                int i40 = i2 + 2;
                                st.z0(149, (bArr[i40] >> 6) & 3);
                                st.z0(150, (bArr[i40] >> 4) & 3);
                                st.z0(151, (bArr[i40] >> 2) & 3);
                                st.z0(152, (bArr[i40] >> 1) & 1);
                                st.z0(153, (bArr[i40] >> 0) & 1);
                                int i41 = i2 + 3;
                                st.z0(154, (bArr[i41] >> 7) & 1);
                                st.z0(155, (bArr[i41] >> 6) & 1);
                                break;
                            case 115:
                                int i42 = i2 + 2;
                                st.z0(156, (bArr[i42] >> 7) & 1);
                                st.z0(157, (bArr[i42] >> 5) & 3);
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        u0.c.f17369a.d(this.f4177f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 173) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        switch (i2) {
            case 0:
                z.k.s(227, 52, 1, iArr[0]);
                break;
            case 1:
                z.k.s(227, 53, 1, iArr[0]);
                break;
            case 2:
                z.k.s(227, 131, 2, iArr[0], iArr[1]);
                break;
            case 3:
                z.k.s(227, 54, 1, iArr[0]);
                break;
            case 4:
                z.k.s(227, 55, 1, iArr[0]);
                break;
            case 5:
                z.k.s(227, 144, 2, iArr[0], iArr[1]);
                break;
            case 6:
                z.k.s(227, 51, 4, iArr[0], this.f4178g[this.f4179h % 2], 0, 0);
                int i3 = this.f4179h + 1;
                this.f4179h = i3;
                this.f4179h = i3 % 2;
                break;
            case 7:
                z.k.s(227, 143, 2, iArr[0], iArr[1]);
                break;
            case 8:
                z.k.s(227, 163, 2, iArr[0], iArr[1]);
                break;
            case 9:
                z.k.s(227, 161, 2, iArr[0], iArr[1]);
                break;
        }
    }

    public final void a3() {
        try {
            if (st.j0().equals("com.syu.carinfo.xc.tule.XCTuleCDCarCD")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.xc.tule.XCTuleCDCarCD");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b3() {
        try {
            if (st.j0().equals("com.syu.carinfo.xc.tule.XCTuleCDCarRadio")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.xc.tule.XCTuleCDCarRadio");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
