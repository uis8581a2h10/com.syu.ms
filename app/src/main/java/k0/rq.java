package k0;

import android.content.Intent;
import android.opengl.GLES10;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class rq extends nt {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f9970l = 255;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f9971m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9973c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9974d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 13}, new int[]{7, 2}, new int[]{8, 18}, new int[]{9, 26}, new int[]{10, 1}, new int[]{11, 12}, new int[]{12, 55}, new int[]{13, 63}, new int[]{14, 3}, new int[]{15, 28}, new int[]{16, 66}, new int[]{17, 4}, new int[]{18, 27}, new int[]{19, 65}, new int[]{20, 63}, new int[]{21, 7}, new int[]{22, 8}, new int[]{23, 0}, new int[]{24, 31}, new int[]{25, 30}, new int[]{26, 29}, new int[]{27, -1}, new int[]{28, -1}, new int[]{29, 74}, new int[]{30, 75}, new int[]{31, 54}, new int[]{32, -1}, new int[]{33, 21}, new int[]{34, -1}, new int[]{35, 53}, new int[]{36, 40}, new int[]{37, 41}, new int[]{38, 42}, new int[]{39, 43}, new int[]{40, 44}, new int[]{41, 45}, new int[]{42, 64}, new int[]{43, 6}, new int[]{44, 5}, new int[]{45, 18}, new int[]{46, 25}, new int[]{47, 58}, new int[]{48, 49}, new int[]{49, 40}, new int[]{50, 41}, new int[]{51, 42}, new int[]{52, 43}, new int[]{53, 44}, new int[]{54, 45}, new int[]{55, 46}, new int[]{56, 47}, new int[]{57, 48}, new int[]{58, 50}, new int[]{59, 51}, new int[]{60, -1}, new int[]{61, 31}, new int[]{62, 30}, new int[]{63, 38}, new int[]{64, 11}, new int[]{65, 56}, new int[]{66, 56}, new int[]{67, 55}, new int[]{68, 34}, new int[]{69, 35}, new int[]{70, 32}, new int[]{71, 33}, new int[]{72, 25}, new int[]{73, 62}, new int[]{74, 1}, new int[]{75, 72}, new int[]{76, 71}, new int[]{77, -1}, new int[]{78, 1}, new int[]{79, 1}, new int[]{80, 1}, new int[]{81, 13}, new int[]{82, 53}, new int[]{83, 34}, new int[]{84, 33}, new int[]{85, 35}, new int[]{86, 32}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9975e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f9976f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o1.g0 f9977g = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9978h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9979i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f9980j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f9981k = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = rq.f9970l;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13) {
                    z.k.s(227, 192, 1, 0);
                } else {
                    z.k.s(227, 192, 1, 1);
                }
                rq.f9970l = u0.b.D;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(rq.this.f9981k);
            rq.this.f9979i = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x003c  */
        /* JADX WARN: Code duplicated, block: B:11:0x0045  */
        /* JADX WARN: Code duplicated, block: B:12:0x004e  */
        @Override // java.lang.Runnable
        public void run() {
            rq rqVar = rq.this;
            int i2 = rqVar.f9979i - 1;
            rqVar.f9979i = i2;
            if (i2 <= 0) {
                l0.b0.p0(rqVar.f9981k);
                rq.this.f9979i = 5;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                rq rqVar2 = rq.this;
                rqVar2.d3(rqVar2.f9977g.b(1, 0), false);
                int i3 = pt.f9195c;
                switch (i3) {
                    case 224:
                        z.k.s(227, 198, 3, 14, 0, 0);
                        break;
                    case 225:
                        z.k.s(227, 198, 3, 14, 1, 0);
                        break;
                    case 226:
                        z.k.s(227, 198, 3, 14, 2, 0);
                        break;
                    default:
                        switch (i3) {
                            case 240:
                                z.k.s(227, 198, 3, 14, 0, 0);
                                break;
                            case i.a.Theme_actionModeShareDrawable /* 241 */:
                                z.k.s(227, 198, 3, 14, 1, 0);
                                break;
                            case i.a.Theme_actionModeFindDrawable /* 242 */:
                                z.k.s(227, 198, 3, 14, 2, 0);
                                break;
                        }
                        break;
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
        this.f9977g.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8831h = 0;
        int i2 = pt.f9195c;
        switch (i2) {
            case 224:
            case 226:
                otVar.f8832i = 0;
                otVar.f8835l = 0;
                break;
            default:
                switch (i2) {
                    case 240:
                    case i.a.Theme_actionModeFindDrawable /* 242 */:
                        otVar.f8832i = 1;
                        otVar.f8835l = 0;
                        break;
                }
            case 225:
                otVar.f8832i = 1;
                otVar.f8835l = 1;
                break;
        }
        switch (i2) {
            case 240:
            case i.a.Theme_actionModeShareDrawable /* 241 */:
            case i.a.Theme_actionModeFindDrawable /* 242 */:
            case i.a.Theme_actionModeWebSearchDrawable /* 243 */:
                u0.c.f17369a.a(this.f9976f, 1);
                break;
        }
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
        u0.c.f17381m.a(this.f9980j, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 22) {
            st.z0(1031, ((bArr[i2 + 2] & 255) | ((bArr[i2 + 3] << 8) & 65280)) / 16);
        }
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f9973c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f9974d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f9973c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f9972b = i4;
                    break;
                }
                i4++;
            }
            int i6 = this.f9973c;
            if (i6 == 21) {
                for (int i7 = 0; i7 < (b4 & 255); i7++) {
                    l0.b0.l0(7, 0);
                }
                l0.b0.l0(7, 1);
                return;
            }
            if (i6 == 22) {
                for (int i8 = 0; i8 < (b4 & 255); i8++) {
                    l0.b0.l0(8, 0);
                }
                l0.b0.l0(8, 1);
                return;
            }
            if (i6 != 24) {
                if (i6 != 25) {
                    if (i6 == 34) {
                        if ((b4 & 255) == 1) {
                            switch (pt.f9195c) {
                                case 240:
                                case i.a.Theme_actionModeShareDrawable /* 241 */:
                                case i.a.Theme_actionModeFindDrawable /* 242 */:
                                case i.a.Theme_actionModeWebSearchDrawable /* 243 */:
                                    c3();
                                    break;
                            }
                        }
                        return;
                    }
                    if (i6 != 61) {
                        if (i6 != 62) {
                            int i9 = b4 & 255;
                            if (i9 == 1) {
                                if (i4 < iArr.length) {
                                    l0.b0.l0(iArr[i4][1], 0);
                                    return;
                                }
                                return;
                            } else {
                                if (i9 == 0) {
                                    int i10 = this.f9972b;
                                    if (i10 < iArr.length && i10 != 255) {
                                        l0.b0.l0(iArr[i10][1], 1);
                                    }
                                    this.f9972b = 255;
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
                for (int i11 = 0; i11 < (b4 & 255); i11++) {
                    l0.b0.l0(30, 0);
                }
                l0.b0.l0(30, 1);
                return;
            }
            for (int i12 = 0; i12 < (b4 & 255); i12++) {
                l0.b0.l0(31, 0);
            }
            l0.b0.l0(31, 1);
            return;
        }
        if (b2 == 39) {
            int i13 = i2 + 2;
            st.z0(10, (bArr[i13] >> 7) & 1);
            st.z0(11, (bArr[i13] >> 6) & 1);
            st.z0(12, (bArr[i13] >> 5) & 1);
            st.z0(13, (bArr[i13] >> 3) & 1);
            st.z0(14, (bArr[i13] >> 2) & 1);
            int i14 = i2 + 3;
            st.z0(18, (bArr[i14] >> 7) & 1);
            st.z0(19, (bArr[i14] >> 6) & 1);
            st.z0(20, (bArr[i14] >> 5) & 1);
            st.z0(21, bArr[i2 + 8] & 255);
            int i15 = i2 + 6;
            st.z0(37, (bArr[i15] >> 0) & 1);
            st.z0(65, (bArr[i15] >> 7) & 1);
            st.z0(16, (bArr[i15] >> 6) & 1);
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
            } else if (i17 == 32) {
                st.z0(27, -3);
            } else if (((bArr[i15] >> 0) & 1) == 1) {
                if (i17 < 1 || i17 > 31) {
                    st.z0(27, -1);
                } else {
                    st.z0(27, (i17 * 10) + 590);
                }
            } else if (i17 >= 1 && i17 <= 29) {
                st.z0(27, (i17 * 5) + 175);
            } else if (i17 < 48 || i17 > 51) {
                st.z0(27, -1);
            } else {
                st.z0(27, ((i17 - 48) * 5) + 160);
            }
            if (i19 == 0) {
                st.z0(28, -2);
                return;
            }
            if (i19 == 32) {
                st.z0(28, -3);
                return;
            }
            if (((bArr[i15] >> 0) & 1) == 1) {
                if (i19 < 1 || i19 > 31) {
                    st.z0(28, -1);
                    return;
                } else {
                    st.z0(28, (i19 * 10) + 590);
                    return;
                }
            }
            if (i19 >= 1 && i19 <= 29) {
                st.z0(28, (i19 * 5) + 175);
                return;
            } else if (i19 < 48 || i19 > 51) {
                st.z0(28, -1);
                return;
            } else {
                st.z0(28, ((i19 - 48) * 5) + 160);
                return;
            }
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, true, GLES10.GL_AMBIENT);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 59) {
            st.z0(109, bArr[i2 + 2] & 255);
            st.z0(110, bArr[i2 + 3] & 255);
            st.z0(111, bArr[i2 + 4] & 255);
            st.z0(112, bArr[i2 + 5] & 255);
            st.z0(113, bArr[i2 + 6] & 255);
            int i20 = i2 + 7;
            st.z0(114, (bArr[i20] >> 5) & 1);
            st.z0(115, (bArr[i20] >> 4) & 1);
            st.z0(116, (bArr[i20] >> 0) & 15);
            st.z0(117, bArr[i2 + 8] & 255);
            return;
        }
        switch (b2) {
            case 34:
                u0.d.R2(l0.c0.K0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.K0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.K0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.K0(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i21 = i2 + 2;
                int i22 = bArr[i21] & 255;
                int i23 = i2 + 3;
                int i24 = bArr[i23] & 255;
                int i25 = i2 + 4;
                int i26 = bArr[i25] & 255;
                int i27 = i2 + 5;
                int i28 = bArr[i27] & 255;
                if (i22 == 0 && i24 == 0 && i26 == 0 && i28 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i22 || l0.c0.f13058h != i24 || l0.c0.f13059i != i26 || l0.c0.f13060j != i28) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i22;
                l0.c0.f13058h = i24;
                l0.c0.f13059i = i26;
                l0.c0.f13060j = i28;
                u0.d.D2(l0.c0.K0(bArr[i21] & 255));
                u0.d.E2(l0.c0.K0(bArr[i23] & 255));
                u0.d.F2(l0.c0.K0(bArr[i25] & 255));
                u0.d.G2(l0.c0.K0(bArr[i27] & 255));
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
                st.z0(0, (b5 >> 2) & 1);
                int i29 = i2 + 3;
                l0.c0.N1((bArr[i29] >> 5) & 1, (bArr[i29] >> 4) & 1, 0);
                break;
            default:
                switch (b2) {
                    case 53:
                        st.z0(102, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                        st.z0(103, ((bArr[i2 + 9] << 16) & Spanned.SPAN_PRIORITY) | (65280 & (bArr[i2 + 10] << 8)) | (bArr[i2 + 11] & 255));
                        st.z0(104, (bArr[i2 + 12] >> 6) & 1);
                        int i30 = bArr[i2 + 8] & 255;
                        if (i30 == 255 || i30 == 0) {
                            u0.d.A3(0);
                        } else {
                            u0.d.A3((i30 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                        }
                        break;
                    case 54:
                        int i31 = i2 + 6;
                        st.z0(105, ((((bArr[i31] >> 7) & 1) << 9) & 512) | ((((bArr[i31] >> 3) & 1) << 8) & 256) | (bArr[i2 + 2] & 255));
                        st.z0(106, ((((bArr[i31] >> 2) & 1) << 8) & 256) | ((((bArr[i31] >> 6) & 1) << 9) & 512) | (bArr[i2 + 3] & 255));
                        st.z0(107, ((((bArr[i31] >> 5) & 1) << 9) & 512) | ((((bArr[i31] >> 1) & 1) << 8) & 256) | (bArr[i2 + 4] & 255));
                        st.z0(108, (bArr[i2 + 5] & 255) | ((((bArr[i31] >> 0) & 1) << 8) & 256) | ((((bArr[i31] >> 4) & 1) << 9) & 512));
                        break;
                    case 55:
                        st.z0(98, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
                        st.z0(99, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                        st.z0(100, ((bArr[i2 + 6] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
                        st.z0(101, (bArr[i2 + 10] & 255) | ((bArr[i2 + 9] << 8) & 65280));
                        break;
                    case 56:
                        st.z0(119, bArr[i2 + 2] & 255);
                        st.z0(120, bArr[i2 + 3] & 255);
                        st.z0(121, bArr[i2 + 4] & 255);
                        st.z0(122, bArr[i2 + 5] & 255);
                        st.z0(123, bArr[i2 + 6] & 255);
                        st.z0(124, bArr[i2 + 7] & 255);
                        st.z0(125, bArr[i2 + 8] & 255);
                        st.z0(126, bArr[i2 + 9] & 255);
                        st.z0(127, bArr[i2 + 10] & 255);
                        st.z0(128, bArr[i2 + 11] & 255);
                        st.z0(129, bArr[i2 + 12] & 255);
                        int i32 = i2 + 13;
                        st.z0(130, (bArr[i32] >> 7) & 1);
                        st.z0(131, (bArr[i32] >> 6) & 1);
                        st.z0(132, (bArr[i32] >> 1) & 1);
                        break;
                    case 57:
                        st.z0(133, (bArr[i2 + 4] >> 4) & 15);
                        st.z0(134, bArr[i2 + 5] & 255);
                        st.z0(135, bArr[i2 + 6] & 255);
                        st.z0(136, bArr[i2 + 7] & 255);
                        st.z0(137, bArr[i2 + 8] & 255);
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f9977g.j();
        u0.c.f17381m.d(this.f9980j);
        l0.b0.p0(this.f9981k);
        u0.c.f17369a.d(this.f9976f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 138) {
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
            if (iArr[0] == 239) {
                d3(iArr[1], true);
                return;
            } else {
                z.k.s(227, 198, 3, iArr[0], iArr[1], iArr[2]);
                return;
            }
        }
        if (i2 == 2) {
            z.k.s(227, 197, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 3) {
            z.k.s(227, 201, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 5) {
            z.k.s(227, 202, 1, iArr[0]);
        } else if (i2 == 6) {
            z.k.s(227, 199, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
        } else {
            if (i2 != 7) {
                return;
            }
            z.k.s(227, 200, 2, iArr[0], iArr[1]);
        }
    }

    public final void c3() {
        try {
            if (st.j0().equals("com.syu.carinfo.rzc.xima.LZ_NissanInfinitiCdAct")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.xima.LZ_NissanInfinitiCdAct");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void d3(int i2, boolean z2) {
        st.z0(118, i2);
        if (z2) {
            z.k.s(227, 198, 3, 24, i2, 0);
        }
        f9971m = i2;
        int iB = this.f9977g.b(1, 0);
        int i3 = f9971m;
        if (iB != i3) {
            this.f9977g.g(1, i3);
        }
    }
}
