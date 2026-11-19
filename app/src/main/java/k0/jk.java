package k0;

import android.app.ActivityManager;
import android.content.Intent;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import android.widget.Toast;
import app.App;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class jk extends nt {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Toast f6896s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static String f6897t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Runnable f6898u = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6899b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6902e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f6905h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f6907j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6900c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f6901d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{4, 13}, new int[]{5, 18}, new int[]{8, 3}, new int[]{9, 4}, new int[]{12, 2}, new int[]{15, 29}, new int[]{16, 6}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6903f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f6904g = {new int[]{1, 25}, new int[]{6, 6}, new int[]{10, 40}, new int[]{11, 41}, new int[]{12, 42}, new int[]{13, 43}, new int[]{14, 44}, new int[]{15, 45}, new int[]{16, 16}, new int[]{17, 11}, new int[]{18, 58}, new int[]{22, 38}, new int[]{23, 3}, new int[]{24, 4}, new int[]{25, 32}, new int[]{26, 33}, new int[]{27, 34}, new int[]{28, 35}, new int[]{29, 32}, new int[]{30, 33}, new int[]{31, 53}, new int[]{32, 1}, new int[]{33, 1}, new int[]{37, 1}, new int[]{40, 18}, new int[]{43, 5}, new int[]{44, 2}, new int[]{49, 56}, new int[]{55, 55}, new int[]{57, 25}, new int[]{63, 38}, new int[]{64, 55}, new int[]{65, 24}, new int[]{66, 38}, new int[]{67, 64}, new int[]{69, 7}, new int[]{70, 8}, new int[]{75, 21}, new int[]{77, 3}, new int[]{78, 4}, new int[]{86, 22}, new int[]{87, 27}, new int[]{88, 28}, new int[]{97, 72}, new int[]{98, 71}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f6906i = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6908k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6909l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6910m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f6911n = new c();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6912o = 5;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f6913p = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f6914q = new e();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f6915r = new f();

    public class a implements Runnable {

        /* JADX INFO: renamed from: k0.jk$a$a, reason: collision with other inner class name */
        public class RunnableC0066a implements Runnable {

            /* JADX INFO: renamed from: k0.jk$a$a$a, reason: collision with other inner class name */
            public class RunnableC0067a implements Runnable {
                public RunnableC0067a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    jk.this.f6905h = null;
                }
            }

            public RunnableC0066a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Intent intent = new Intent("com.syu.execute_tts");
                intent.putExtra("raw_text", jk.this.f6905h);
                intent.setPackage("com.syu.voice");
                App.c().startService(intent);
                o1.l.a().postDelayed(new RunnableC0067a(), 10000L);
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            jk.this.n3();
            o1.l.a().postDelayed(new RunnableC0066a(), 1000L);
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (jk.f6896s == null) {
                Toast unused = jk.f6896s = Toast.makeText(App.c(), ProxyProperties.LOCAL_EXCL_LIST, 1);
            }
            jk.f6896s.setText(jk.f6897t);
            jk.f6896s.show();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            byte b2 = DateFormat.is24HourFormat(App.c()) ? (byte) 1 : (byte) 0;
            int i3 = time.hour;
            byte b3 = (byte) i3;
            byte b4 = (byte) time.minute;
            if (i3 > 12) {
                time.hour = i3 - 12;
                i2 = 1;
            } else {
                i2 = 0;
            }
            z.k.s(227, 10, -53, 0, 0, 0, b3, b4, b2, i2, 0, 0, 0);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            jk jkVar = jk.this;
            jkVar.f6909l = 0;
            jkVar.f6910m = 0;
            l0.b0.b(jkVar.f6914q);
            jk.this.f6912o = 5;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            jk jkVar = jk.this;
            int i2 = jkVar.f6912o - 1;
            jkVar.f6912o = i2;
            if (i2 <= 0) {
                l0.b0.p0(jkVar.f6914q);
                jk.this.f6912o = 5;
            }
            switch (pt.f9191a) {
                case 1507771:
                    z.k.s(227, 2, 36, 9, 49);
                    break;
                case 3146172:
                    z.k.s(227, 2, 36, 8, 49);
                    break;
                case 4063675:
                    z.k.s(227, 2, 36, 2, 49);
                    break;
                case 4129211:
                    z.k.s(227, 2, 36, 3, 49);
                    break;
                case 4194747:
                    z.k.s(227, 2, 36, 4, 49);
                    break;
                case 4194748:
                    z.k.s(227, 2, 36, 23, 49);
                    break;
                case 4260283:
                    z.k.s(227, 2, 36, 5, 49);
                    break;
                case 4325819:
                    z.k.s(227, 2, 36, 6, 49);
                    break;
                case 4587963:
                    z.k.s(227, 2, 36, 14, 49);
                    break;
                case 5308859:
                    z.k.s(227, 2, 36, 7, 49);
                    break;
                case 6095291:
                    z.k.s(227, 2, 36, 13, 49);
                    break;
                case 7143867:
                    z.k.s(227, 2, 36, 11, 49);
                    break;
                case 7209403:
                    z.k.s(227, 2, 36, 12, 49);
                    break;
                case 8651195:
                    z.k.s(227, 2, 36, 16, 49);
                    break;
                case 15204795:
                    if (App.c().getResources().getConfiguration().orientation != 1) {
                        z.k.s(227, 2, 36, 19, 49);
                    } else {
                        z.k.s(227, 2, 36, 20, 49);
                    }
                    break;
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            jk.a3();
        }
    }

    public static void a3() {
        int[] iArr = new int[15];
        int i2 = 0;
        for (int i3 = 0; i3 < 15; i3++) {
            iArr[i3] = 32;
        }
        iArr[0] = 13;
        iArr[1] = 145;
        iArr[2] = b3();
        int i4 = u0.b.D;
        if (i4 == 1) {
            int i5 = w0.d.f17791h;
            if (i5 - 65536 == 0) {
                iArr[3] = 48;
                iArr[4] = 49;
                iArr[5] = 32;
                int i6 = w0.d.f17792i;
                iArr[6] = i6 / 10000 == 0 ? (i6 / 10000) + 32 : (i6 / 10000) + 48;
                iArr[7] = ((i6 % 10000) / 1000) + 48;
                iArr[8] = ((i6 % 1000) / 100) + 48;
                iArr[9] = 46;
                iArr[10] = ((i6 % 100) / 10) + 48;
            } else if (1 == i5 - 65536 || 2 == i5 - 65536) {
                iArr[3] = 49;
                iArr[4] = 48;
                iArr[5] = 32;
                int i7 = w0.d.f17792i;
                iArr[6] = i7 / 10000 == 0 ? (i7 / 10000) + 32 : (i7 / 10000) + 48;
                iArr[7] = ((i7 % 10000) / 1000) + 48;
                iArr[8] = ((i7 % 1000) / 100) + 48;
                iArr[9] = 46;
                iArr[10] = ((i7 % 100) / 10) + 48;
            } else if (i5 - 0 == 0) {
                iArr[3] = 48;
                iArr[4] = 49;
                iArr[5] = 32;
                int i8 = w0.d.f17792i;
                if (i8 / 1000 == 0) {
                    iArr[6] = ((i8 % 1000) / 100) + 48;
                    iArr[7] = ((i8 % 100) / 10) + 48;
                    iArr[8] = (i8 % 10) + 48;
                    iArr[9] = 32;
                    iArr[10] = 32;
                } else {
                    iArr[6] = (i8 % 10000) / 1000;
                    iArr[7] = ((i8 % 1000) / 100) + 48;
                    iArr[8] = ((i8 % 100) / 10) + 48;
                    iArr[9] = (i8 % 10) + 48;
                    iArr[10] = 32;
                }
            } else {
                iArr[3] = 48;
                iArr[4] = 51;
                iArr[5] = 32;
                int i9 = w0.d.f17792i;
                if (i9 / 1000 == 0) {
                    iArr[6] = ((i9 % 1000) / 100) + 48;
                    iArr[7] = ((i9 % 100) / 10) + 48;
                    iArr[8] = (i9 % 10) + 48;
                    iArr[9] = 32;
                    iArr[10] = 32;
                } else {
                    iArr[6] = (i9 % 10000) / 1000;
                    iArr[7] = ((i9 % 1000) / 100) + 48;
                    iArr[8] = ((i9 % 100) / 10) + 48;
                    iArr[9] = (i9 % 10) + 48;
                    iArr[10] = 32;
                }
            }
        } else if ((i4 == 8 || i4 == 9) && u0.b.v3 != 0) {
            int i10 = u0.b.u3 % 1000;
            iArr[3] = i10 / 100;
            int i11 = (i10 % 100) / 10;
            iArr[4] = i11 == 0 ? 48 : i11 + 48;
            iArr[5] = (i10 % 10) + 48;
            iArr[6] = 32;
            iArr[7] = 48;
            int i12 = u0.b.v3 % 1000;
            iArr[8] = i12 / 100;
            int i13 = (i12 % 100) / 10;
            iArr[9] = i13 == 0 ? 48 : i13 + 48;
            iArr[10] = (i12 % 10) + 48;
        }
        int[] iArr2 = new int[16];
        iArr2[0] = 227;
        while (i2 < 15) {
            int i14 = i2 + 1;
            iArr2[i14] = (byte) iArr[i2];
            i2 = i14;
        }
        z.k.s(iArr2);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    public static int b3() {
        int i2 = u0.b.D;
        int i3 = 13;
        if (i2 == 1) {
            int i4 = w0.d.f17791h;
            if (i4 - 65536 == 0) {
                i3 = 1;
            } else if (1 == i4 - 65536) {
                i3 = 2;
            } else if (2 == i4 - 65536) {
                i3 = 3;
            } else if (i4 + 0 == 0) {
                i3 = 4;
            } else {
                i3 = 1 == i4 - 0 ? 5 : 0;
            }
        } else if (i2 == 2) {
            i3 = 10;
        } else if (i2 != 13) {
            switch (i2) {
                case 4:
                    if (o0.e.H == 1) {
                        i3 = 6;
                    }
                    break;
                case 5:
                    i3 = 12;
                    break;
                case 6:
                    i3 = 8;
                    break;
                case 7:
                    i3 = 11;
                    break;
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    i3 = 23;
                    break;
            }
        } else {
            i3 = 12;
        }
        if (u0.b.f17342o == 1) {
            return 16;
        }
        return i3;
    }

    public static int c3(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 3;
        }
        if (i2 != 3) {
            return i2 != 4 ? 15 : 9;
        }
        return 6;
    }

    public static void d3(String str) {
        f6897t = str;
        o1.m.a().post(f6898u);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8831h = 0;
        switch (pt.f9191a) {
            case 1507771:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8835l = 0;
                if (App.c().getResources().getConfiguration().orientation != 1) {
                    this.f8513a.f8835l = 1;
                }
                break;
            case 4063675:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8835l = 1;
                u0.c.f17381m.a(this.f6915r, 1);
                u0.c.f17369a.a(this.f6915r, 1);
                w0.e.f17810a.a(this.f6915r, 1);
                w0.e.f17814e.a(this.f6915r, 1);
                break;
            case 4129211:
            case 7209403:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8835l = 0;
                break;
            case 4194747:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8835l = 0;
                break;
            case 4194748:
            case 4325819:
            case 15204795:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8835l = 0;
                break;
            case 4260283:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8835l = 1;
                otVar.f8832i = 0;
                break;
            case 4587963:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8835l = 1;
                break;
            case 5308859:
            case 8651195:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8835l = 1;
                otVar.f8832i = 0;
                st.A(this.f6911n);
                break;
            case 6095291:
            case 7143867:
                otVar.f8824a = null;
                otVar.f8835l = 1;
                otVar.f8832i = 0;
                break;
        }
        if (App.c().getResources().getConfiguration().orientation != 1) {
            ot otVar2 = this.f8513a;
            otVar2.f8829f = 1;
            otVar2.f8832i = 1;
        } else {
            ot otVar3 = this.f8513a;
            otVar3.f8829f = 0;
            otVar3.f8832i = 0;
        }
        ot otVar4 = this.f8513a;
        otVar4.f8828e = 1;
        otVar4.f8830g = 0;
        otVar4.f8825b = 0;
        otVar4.f8826c = 0;
        otVar4.f8827d = 0;
        otVar4.f8838o = 1;
        o1.y yVar = u0.c.f17381m;
        yVar.a(this.f6913p, 1);
        yVar.a(this.f6915r, 1);
        w0.e.f17810a.a(this.f6915r, 1);
        w0.e.f17814e.a(this.f6915r, 1);
        u0.c.f17369a.a(this.f6915r, 1);
        if (pt.f9191a != 4587963) {
            this.f8513a.f8840q = 0;
        } else {
            this.f8513a.f8840q = 1;
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        byte b2;
        int i10;
        int i11;
        int i12;
        int[][] iArr;
        int i13;
        int[][] iArr2;
        int i14;
        int i15;
        byte b3 = bArr[i2 + 1];
        if (b3 == -90) {
            st.z0(145, bArr[i2 + 2]);
            st.z0(146, bArr[i2 + 3]);
            st.z0(147, bArr[i2 + 4]);
            st.z0(148, bArr[i2 + 5]);
            st.z0(149, bArr[i2 + 6]);
            st.z0(150, bArr[i2 + 7]);
            int i16 = i2 + 8;
            st.z0(151, (bArr[i16] >> 4) & 1);
            st.z0(152, (bArr[i16] >> 3) & 1);
            st.z0(153, (bArr[i16] >> 0) & 7);
            st.z0(154, bArr[i2 + 9]);
            return;
        }
        if (b3 == -87) {
            int i17 = i2 + 2;
            st.z0(155, (bArr[i17] >> 7) & 1);
            st.z0(156, (bArr[i17] >> 4) & 7);
            if (this.f6908k != ((bArr[i17] >> 4) & 7)) {
                int i18 = (bArr[i17] >> 4) & 7;
                this.f6908k = i18;
                if (i18 == 3) {
                    int i19 = u0.b.D;
                    if (i19 == 13 || i19 == 11) {
                        l0.b0.l0(5, 0);
                        l0.b0.l0(5, 1);
                        u0.b.f17306c.c(0);
                    }
                } else if (i18 == 5 && !o1.u.S(a.b.Q)) {
                    o1.u.f(a.b.R);
                }
            }
            int i20 = this.f6908k;
            if (i20 == 1 || i20 == 4) {
                st.z0(157, (bArr[i2 + 4] & 255) | ((bArr[i2 + 3] << 8) & 65280));
                return;
            } else {
                if (i20 == 2) {
                    st.z0(158, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                    st.z0(159, bArr[i2 + 8] & 255);
                    st.z0(160, bArr[i2 + 9] & 255);
                    return;
                }
                return;
            }
        }
        if (b3 == -24) {
            byte b4 = bArr[i2 + 2];
            byte b5 = bArr[i2 + 3];
            byte b6 = bArr[i2 + 4];
            byte b7 = bArr[i2 + 6];
            byte b8 = bArr[i2 + 8];
            this.f6907j = null;
            switch (b5) {
                case 17:
                    this.f6907j = "请在预定停车位旁边横向暂时停车，选择停车方法";
                    break;
                case 18:
                    this.f6907j = "请使用方向键和旋转键调节蓝色线框到预定停车位，请确定红色线没有与障碍物重叠后按决定键";
                    break;
                case 19:
                    this.f6907j = "请按开始键启动引擎";
                    break;
                case 20:
                    this.f6907j = "开始进库引导，请直接确认车辆周围的安全";
                    break;
                case 21:
                    this.f6907j = "请选择方向盘直到线框颜色变绿为止";
                    break;
                case 22:
                    this.f6907j = "进入线框后请挂倒车档";
                    break;
                case 23:
                    this.f6907j = "请旋转方向盘直至橙色线与蓝色线重合为止";
                    break;
                case 24:
                    this.f6907j = "倒车退入蓝色线框";
                    break;
                case 25:
                    this.f6907j = "请选择方向盘到直行方向为止";
                    break;
                case 26:
                    this.f6907j = "倒车退入预定停车位";
                    break;
                case 27:
                    this.f6907j = "结束引导";
                    break;
                case 28:
                    this.f6907j = "开始纵向停车引导，请直接确认车辆周围的安全";
                    break;
                case 29:
                    this.f6907j = "请旋转方向盘直至橙色线与绿色线重合为止";
                    break;
                case 30:
                    this.f6907j = "倒车退入绿色线框";
                    break;
                case 31:
                    this.f6907j = "倒车退入绿色线框后，请反向旋转方向盘";
                    break;
                default:
                    switch (b5) {
                        case 33:
                            this.f6907j = "请直接确认车辆周围的安全";
                            break;
                        case 34:
                            this.f6907j = "请右转方向盘，直到线框延时变蓝为止";
                            break;
                        case 35:
                            this.f6907j = "请左转方向盘，直到线框延时变蓝为止";
                            break;
                        case 36:
                            this.f6907j = "请保持方向盘方向，前进进入蓝色线框";
                            break;
                        case 37:
                            this.f6907j = "请使用方向键和旋转键，调节蓝色线框到预定停车位";
                            break;
                        case 38:
                            this.f6907j = "请确认红色线没有与障碍物重叠后，按下开始键";
                            break;
                        case 39:
                            this.f6907j = "请向右转方向盘，直至橙色线与蓝色线重合为止";
                            break;
                        case 40:
                            this.f6907j = "请向左转方向盘，直至橙色线与蓝色线重合为止";
                            break;
                        case 41:
                            this.f6907j = "请确认线框变蓝后，保存方向盘前进进入蓝色线框";
                            break;
                        case 42:
                            this.f6907j = "请保持方向盘方向，倒车退入蓝色线框";
                            break;
                        case 43:
                            this.f6907j = "请右转方向盘回到直行方向";
                            break;
                        case 44:
                            this.f6907j = "请左转方向盘回到直行方向";
                            break;
                        case 45:
                            this.f6907j = "请向右转方向盘直到框线颜色变绿为止";
                            break;
                        case 46:
                            this.f6907j = "请向左转方向盘直到框线颜色变绿为止";
                            break;
                        case 47:
                            this.f6907j = "请保持方向盘方向，进入绿色线框";
                            break;
                        case 48:
                            this.f6907j = "请向右转方向盘，直至橙色线与绿色线重合为止";
                            break;
                        case 49:
                            this.f6907j = "请向左转方向盘，直至橙色线与绿色线重合为止";
                            break;
                        case 50:
                            this.f6907j = "请确认线框变绿后，包车方向盘前进进入绿色线框";
                            break;
                        case 51:
                            this.f6907j = "请保持方向盘方向，倒车退入绿色线框";
                            break;
                        case 52:
                            this.f6907j = "请保持方向盘方向，前进进入黄色线框";
                            break;
                        case 53:
                            this.f6907j = "不能引导";
                            d3("因车辆向前移动了");
                            break;
                        case 54:
                            this.f6907j = "不能引导";
                            d3("因车辆向后移动了");
                            break;
                        case 55:
                            this.f6907j = "不能引导";
                            d3("红色线框状态下车辆已经移动");
                            break;
                        case 56:
                            this.f6907j = "不能引导";
                            d3("方向盘动作过大");
                            break;
                        case 57:
                            this.f6907j = "不能引导";
                            d3("车辆移动超过线框范围");
                            break;
                        case 58:
                            this.f6907j = "不能引导";
                            d3("线框重合前车辆已经移动");
                            break;
                        case 59:
                            this.f6907j = "不能引导";
                            d3("距离目标线框过远");
                            break;
                        case 60:
                            this.f6907j = "不能引导";
                            d3("车辆速度过快");
                            break;
                        case 61:
                            this.f6907j = "不能引导";
                            d3("车辆已到线框前但向后移动了");
                            break;
                        case 62:
                            this.f6907j = "不能引导";
                            break;
                        case 63:
                            this.f6907j = "请微调方向盘使蓝色线与预定停车位相合，并随之倒车进入橙色线框";
                            break;
                        case 64:
                            this.f6907j = "请向右转方向盘直至预定停车位相合为止";
                            break;
                        case 65:
                            this.f6907j = "请向左转方向盘直至预定停车位相合为止";
                            break;
                        case 66:
                            this.f6907j = "请保持方向盘方向倒车";
                            break;
                        case 67:
                            this.f6907j = "请将车辆摆直后停车";
                            break;
                        case 68:
                            this.f6907j = "请选择绿色预备线框或使用方向键旋转键调节蓝色线框到预定停车位置";
                            break;
                        default:
                            switch (b5) {
                                case 80:
                                    this.f6907j = "进入线框后请挂前进挡";
                                    break;
                                case 81:
                                    this.f6907j = "请挂倒车档";
                                    break;
                                case 82:
                                    this.f6907j = "请挂前进挡";
                                    break;
                                case 83:
                                    this.f6907j = "反向旋转方向盘";
                                    break;
                                case 84:
                                    this.f6907j = "请旋转方向盘，直到线框变绿为止，保持方向盘方向前进进入绿色线框";
                                    break;
                                default:
                                    switch (b5) {
                                        case 96:
                                            this.f6907j = "咚        咚         咚";
                                            break;
                                        case 97:
                                            this.f6907j = "咚  咚   咚";
                                            break;
                                        case 98:
                                            this.f6907j = "咚咚咚";
                                            break;
                                        case 99:
                                            this.f6907j = "叮咚";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            String str = this.f6907j;
            if (str != null && this.f6905h != str) {
                i3(str);
            }
            st.z0(141, b4 & 255);
            st.z0(142, b7 & DhcpPacket.DHCP_DOMAIN_NAME);
            st.z0(143, b6 & 255);
            st.z0(144, b8 & 255);
            return;
        }
        if (b3 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b3 == 49) {
            byte b9 = bArr[i2 + 2];
            byte b10 = bArr[i2 + 3];
            byte b11 = bArr[i2 + 4];
            byte b12 = bArr[i2 + 6];
            byte b13 = bArr[i2 + 7];
            int i21 = i2 + 8;
            byte b14 = bArr[i21];
            int i22 = i2 + 9;
            byte b15 = bArr[i22];
            st.z0(37, (b9 >> 7) & 1);
            st.z0(10, (b9 >> 6) & 1);
            st.z0(13, (b9 >> 3) & 1);
            st.z0(30, (b9 >> 0) & 7);
            st.z0(72, (b10 >> 7) & 1);
            st.z0(11, (b10 >> 6) & 1);
            st.z0(12, (b10 >> 3) & 3);
            st.z0(14, (b10 >> 2) & 1);
            st.z0(67, (b10 >> 1) & 1);
            st.z0(79, (b11 >> 7) & 1);
            st.z0(33, (b11 >> 6) & 1);
            st.z0(16, (b11 >> 5) & 1);
            st.z0(65, (b11 >> 4) & 1);
            st.z0(29, 7 & (b11 >> 0));
            if (bArr[i2 + 5] == 1) {
                l0.b0.l0(62, 0);
                l0.b0.l0(62, 1);
            }
            int i23 = (b12 >> 0) & 15;
            if (i23 != 3) {
                if (i23 == 12) {
                    i4 = 0;
                    i6 = 1;
                } else if (i23 == 5) {
                    i5 = 0;
                    i4 = 1;
                    i6 = 1;
                } else if (i23 != 6) {
                    i4 = 0;
                    i6 = 0;
                } else {
                    i6 = 0;
                    i5 = 0;
                    i4 = 1;
                }
                i5 = i6;
            } else {
                i4 = 0;
                i5 = 0;
                i6 = 1;
            }
            st.z0(19, i4);
            st.z0(20, i6);
            st.z0(18, i5);
            st.z0(77, i23);
            int i24 = (b12 >> 4) & 15;
            if (i24 != 3) {
                if (i24 == 12) {
                    i7 = 0;
                    i9 = 1;
                } else if (i24 == 5) {
                    i8 = 0;
                    i7 = 1;
                    i9 = 1;
                } else if (i24 != 6) {
                    i7 = 0;
                    i9 = 0;
                } else {
                    i9 = 0;
                    i8 = 0;
                    i7 = 1;
                }
                i8 = i9;
            } else {
                i7 = 0;
                i8 = 0;
                i9 = 1;
            }
            st.z0(23, i7);
            st.z0(24, i9);
            st.z0(22, i8);
            st.z0(87, i24);
            st.z0(21, b13 & 255);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                b14 = bArr[i22];
                b15 = bArr[i21];
            }
            byte b16 = b15;
            int i25 = b14 & 255;
            if (i25 == 254) {
                st.z0(27, -2);
                b2 = 255;
            } else {
                if (i25 == 255) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i25);
                }
                b2 = 255;
            }
            int i26 = b16 & b2;
            if (i26 == 254) {
                st.z0(28, -2);
            } else if (i26 == b2) {
                st.z0(28, -3);
            } else {
                st.z0(28, i26);
            }
            byte b17 = bArr[i2 + 10];
            if (b17 == 1) {
                i10 = 0;
                i11 = 0;
                i12 = 1;
            } else if (b17 == 2) {
                i11 = 0;
                i12 = 0;
                i10 = 1;
            } else if (b17 == 3) {
                i12 = 0;
                i10 = 1;
                i11 = 1;
            } else if (b17 != 4) {
                i10 = 0;
                i11 = 0;
                i12 = 0;
            } else {
                i10 = 0;
                i12 = 0;
                i11 = 1;
            }
            st.z0(47, i10);
            st.z0(46, i11);
            st.z0(43, i12);
            st.z0(44, bArr[i2 + 11] & 255);
            int i27 = i2 + 12;
            if ((bArr[i27] & 255) == 254) {
                st.z0(40, -2);
                return;
            } else if ((bArr[i27] & 255) == 255) {
                st.z0(40, -3);
                return;
            } else {
                st.z0(40, bArr[i27] & 255);
                return;
            }
        }
        if (b3 == 53) {
            int i28 = i2 + 7;
            st.z0(113, (bArr[i28] >> 4) & 15);
            st.z0(114, (bArr[i28] >> 0) & 15);
            int i29 = i2 + 8;
            st.z0(115, (bArr[i29] >> 7) & 1);
            st.z0(116, (bArr[i29] >> 6) & 1);
            st.z0(117, (bArr[i29] >> 5) & 1);
            return;
        }
        if (b3 == 65) {
            u0.d.R2(c3(bArr[i2 + 2] & 255));
            u0.d.S2(c3(bArr[i2 + 3] & 255));
            u0.d.T2(c3(bArr[i2 + 4] & 255));
            u0.d.U2(c3(bArr[i2 + 5] & 255));
            int i30 = i2 + 6;
            int i31 = bArr[i30] & 255;
            int i32 = i2 + 7;
            int i33 = bArr[i32] & 255;
            int i34 = i2 + 8;
            int i35 = bArr[i34] & 255;
            int i36 = i2 + 9;
            int i37 = bArr[i36] & 255;
            if (c3(i31) == 15 && c3(i33) == 15 && c3(i35) == 15 && c3(i37) == 15) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i31 || l0.c0.f13058h != i33 || l0.c0.f13059i != i35 || l0.c0.f13060j != i37) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 4;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i31;
            l0.c0.f13058h = i33;
            l0.c0.f13059i = i35;
            l0.c0.f13060j = i37;
            u0.d.D2(c3(bArr[i30] & 255));
            u0.d.E2(c3(bArr[i32] & 255));
            u0.d.F2(c3(bArr[i34] & 255));
            u0.d.G2(c3(bArr[i36] & 255));
            return;
        }
        if (b3 == 72) {
            st.z0(137, bArr[i2 + 4] & 255);
            st.z0(138, bArr[i2 + 5] & 255);
            st.z0(139, bArr[i2 + 6] & 255);
            st.z0(140, bArr[i2 + 7] & 255);
            return;
        }
        if (b3 == 17) {
            byte b18 = bArr[i2 + 4];
            byte b19 = bArr[i2 + 5];
            this.f6900c = b18 & 255;
            int i38 = 0;
            while (true) {
                iArr = this.f6901d;
                if (i38 >= iArr.length) {
                    break;
                }
                int i39 = this.f6900c;
                if (i39 == iArr[i38][0]) {
                    if (i39 == 0) {
                        break;
                    }
                    this.f6899b = i38;
                    break;
                }
                i38++;
            }
            int i40 = b19 & 255;
            if (i40 == 1) {
                if (i38 < iArr.length) {
                    l0.b0.l0(iArr[i38][1], 0);
                }
            } else if (i40 == 0) {
                int i41 = this.f6899b;
                if (i41 < iArr.length) {
                    i13 = 255;
                    if (i41 != 255) {
                        l0.b0.l0(iArr[i41][1], 1);
                    }
                } else {
                    i13 = 255;
                }
                this.f6899b = i13;
            }
            st.i(bArr[i2 + 9], bArr[i2 + 8], true, 540);
            return;
        }
        if (b3 == 18) {
            int i42 = bArr[i2 + 4] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (i42 >> 6) & 1);
                st.z0(2, (i42 >> 7) & 1);
            } else {
                st.z0(1, (i42 >> 7) & 1);
                st.z0(2, (i42 >> 6) & 1);
            }
            st.z0(3, (i42 >> 5) & 1);
            st.z0(4, (i42 >> 4) & 1);
            st.z0(5, (i42 >> 3) & 1);
            return;
        }
        if (b3 == 22) {
            st.z0(99, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(100, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(101, ((bArr[i2 + 6] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
            st.z0(102, (bArr[i2 + 13] & 255) | ((bArr[i2 + 12] << 8) & 65280));
            return;
        }
        if (b3 == 23) {
            st.z0(103, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(104, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(105, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(106, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 9] & 255));
            st.z0(107, ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 11] & 255));
            st.z0(108, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 13] & 255));
            st.z0(109, ((bArr[i2 + 14] << 8) & 65280) | (bArr[i2 + 15] & 255));
            st.z0(110, ((bArr[i2 + 16] << 8) & 65280) | (bArr[i2 + 17] & 255));
            st.z0(111, ((bArr[i2 + 18] << 8) & 65280) | (bArr[i2 + 19] & 255));
            st.z0(112, (bArr[i2 + 21] & 255) | ((bArr[i2 + 20] << 8) & 65280));
            return;
        }
        if (b3 == 33) {
            byte b20 = bArr[i2 + 2];
            byte b21 = bArr[i2 + 3];
            this.f6903f = b20 & 255;
            int i43 = 0;
            while (true) {
                iArr2 = this.f6904g;
                if (i43 >= iArr2.length) {
                    break;
                }
                int i44 = this.f6903f;
                if (i44 == iArr2[i43][0]) {
                    if (i44 == 0) {
                        break;
                    }
                    this.f6902e = i43;
                    break;
                }
                i43++;
            }
            int i45 = this.f6903f;
            if (i45 == 18) {
                k3();
                return;
            }
            if (i45 == 55) {
                m3();
                return;
            }
            if (i45 == 57) {
                l3();
                return;
            }
            int i46 = b21 & 255;
            if (i46 == 1) {
                if (i43 < iArr2.length) {
                    l0.b0.l0(iArr2[i43][1], 0);
                    return;
                }
                return;
            } else {
                if (i46 == 0) {
                    int i47 = this.f6902e;
                    if (i47 < iArr2.length) {
                        i14 = 255;
                        if (i47 != 255) {
                            l0.b0.l0(iArr2[i47][1], 1);
                        }
                    } else {
                        i14 = 255;
                    }
                    this.f6902e = i14;
                    return;
                }
                return;
            }
        }
        if (b3 == 34) {
            byte b22 = bArr[i2 + 2];
            byte b23 = bArr[i2 + 3];
            if (b22 != 1) {
                if (b22 == 2 && b23 != (i15 = this.f6910m)) {
                    if (b23 > i15) {
                        for (int i48 = 0; i48 < b23 - this.f6910m; i48++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                    } else if (b23 < i15) {
                        for (int i49 = 0; i49 < this.f6910m - b23; i49++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                    }
                    this.f6910m = b23;
                    return;
                }
                return;
            }
            int i50 = this.f6909l;
            if (b23 != i50) {
                if (b23 > i50) {
                    for (int i51 = 0; i51 < b23 - this.f6909l; i51++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                } else if (b23 < i50) {
                    for (int i52 = 0; i52 < this.f6909l - b23; i52++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                }
                this.f6909l = b23;
                return;
            }
            return;
        }
        if (b3 != 97) {
            if (b3 != 98) {
                return;
            }
            int i53 = i2 + 2;
            st.z0(178, (bArr[i53] >> 6) & 3);
            st.z0(179, (bArr[i53] >> 5) & 1);
            st.z0(180, (bArr[i53] >> 4) & 1);
            st.z0(181, (bArr[i2 + 3] >> 4) & 1);
            int i54 = i2 + 4;
            st.z0(182, (bArr[i54] >> 4) & 15);
            st.z0(183, 15 & (bArr[i54] >> 0));
            int i55 = i2 + 5;
            st.z0(184, (bArr[i55] >> 7) & 1);
            st.z0(185, (bArr[i55] >> 6) & 1);
            st.z0(186, (bArr[i55] >> 5) & 1);
            st.z0(187, (bArr[i55] >> 4) & 1);
            st.z0(188, (bArr[i55] >> 3) & 1);
            st.z0(189, (bArr[i55] >> 2) & 1);
            st.z0(190, (bArr[i55] >> 1) & 1);
            st.z0(191, (bArr[i55] >> 0) & 1);
            int i56 = i2 + 6;
            st.z0(192, (bArr[i56] >> 7) & 1);
            st.z0(193, (bArr[i56] >> 6) & 1);
            st.z0(194, (bArr[i56] >> 5) & 1);
            int i57 = i2 + 9;
            st.z0(195, (bArr[i57] >> 7) & 1);
            st.z0(196, (bArr[i57] >> 6) & 1);
            return;
        }
        int i58 = i2 + 2;
        st.z0(118, (bArr[i58] >> 7) & 1);
        st.z0(119, (bArr[i58] >> 4) & 7);
        st.z0(120, (bArr[i58] >> 1) & 7);
        st.z0(177, (bArr[i58] >> 0) & 1);
        int i59 = i2 + 3;
        st.z0(121, (bArr[i59] >> 7) & 1);
        st.z0(122, (bArr[i59] >> 4) & 7);
        st.z0(123, (bArr[i59] >> 1) & 7);
        st.z0(123, (bArr[i59] >> 1) & 7);
        st.z0(124, (bArr[i59] >> 0) & 1);
        int i60 = i2 + 4;
        st.z0(125, (bArr[i60] >> 7) & 1);
        st.z0(127, (bArr[i60] >> 6) & 1);
        st.z0(128, (bArr[i60] >> 5) & 1);
        st.z0(129, (bArr[i60] >> 4) & 1);
        st.z0(128, (bArr[i60] >> 5) & 1);
        st.z0(129, (bArr[i60] >> 3) & 3);
        st.z0(130, (bArr[i60] >> 2) & 1);
        st.z0(131, (bArr[i60] >> 1) & 1);
        st.z0(132, (bArr[i60] >> 0) & 1);
        int i61 = i2 + 5;
        st.z0(133, (bArr[i61] >> 6) & 3);
        st.z0(134, (bArr[i61] >> 4) & 3);
        st.z0(135, (bArr[i61] >> 2) & 3);
        st.z0(136, (bArr[i61] >> 0) & 3);
        int i62 = i2 + 6;
        st.z0(161, (bArr[i62] >> 7) & 1);
        st.z0(162, (bArr[i62] >> 5) & 3);
        st.z0(163, (bArr[i62] >> 3) & 3);
        st.z0(164, (bArr[i62] >> 2) & 1);
        st.z0(165, (bArr[i62] >> 1) & 1);
        st.z0(166, (bArr[i62] >> 0) & 1);
        int i63 = i2 + 7;
        st.z0(167, (bArr[i63] >> 7) & 1);
        st.z0(168, (bArr[i63] >> 6) & 1);
        st.z0(169, (bArr[i63] >> 5) & 1);
        st.z0(170, (bArr[i63] >> 4) & 1);
        st.z0(171, (bArr[i63] >> 2) & 3);
        st.z0(172, (bArr[i63] >> 0) & 3);
        int i64 = i2 + 8;
        st.z0(173, (bArr[i64] >> 4) & 1);
        st.z0(174, (bArr[i64] >> 3) & 1);
        st.z0(175, (bArr[i64] >> 2) & 1);
        st.z0(176, (bArr[i64] >> 0) & 3);
    }

    @Override // k0.nt
    public void W2() {
        o1.y yVar = u0.c.f17381m;
        yVar.d(this.f6915r);
        u0.c.f17369a.d(this.f6915r);
        w0.e.f17810a.d(this.f6915r);
        w0.e.f17814e.d(this.f6915r);
        yVar.d(this.f6913p);
        st.r0(this.f6911n);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 197) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 1003) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, 2, i.a.Theme_dialogTitleDecorLayout, 1, 1);
            a.i.a0(100L);
            z.k.s(227, 2, i.a.Theme_dialogTitleDecorLayout, 1, 0);
        }
        switch (i2) {
            case 0:
                if (st.m0(iArr, 2)) {
                    z.k.s(227, 2, 61, iArr[0], iArr[1]);
                }
                break;
            case 1:
                z.k.s(227, 2, i.a.Theme_dialogTitleDecorLayout, iArr[0], iArr[1]);
                break;
            case 2:
                z.k.s(227, 4, 111, iArr[0], iArr[1], iArr[2], iArr[3]);
                break;
            case 3:
                if (st.m0(iArr, 2)) {
                    z.k.s(227, 2, 59, iArr[0], iArr[1]);
                }
                break;
            case 4:
                z.k.s(227, 2, 42, iArr[0], iArr[1]);
                break;
            case 5:
                z.k.s(227, 2, 173, iArr[0], iArr[1]);
                break;
            case 6:
                z.k.s(227, 4, 110, iArr[0], iArr[1], iArr[2], iArr[3]);
                break;
            case 7:
                z.k.s(227, 2, 154, iArr[0], iArr[1]);
                break;
        }
    }

    public final void i3(String str) {
        this.f6905h = str;
        o1.l.a().removeCallbacks(this.f6906i);
        o1.l.a().postDelayed(this.f6906i, 500L);
    }

    public String j3() {
        List<ActivityManager.RunningTaskInfo> runningTasks = a.f.d().getRunningTasks(2);
        if (runningTasks == null || runningTasks.size() <= 0) {
            return null;
        }
        try {
            return runningTasks.get(0).topActivity.getClassName();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void k3() {
        try {
            if (j3().equals("com.syu.carinfo.wc.infeinidi.WcInfeinidiCarSet")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.wc.infeinidi.WcInfeinidiCarSet");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void l3() {
        try {
            if (j3().equals("com.syu.carinfo.wc.infeinidi.WcInfinitCarInfo")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.wc.infeinidi.WcInfinitCarInfo");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void m3() {
        try {
            if (j3().equals("com.syu.carinfo.wc.infeinidi.WcInfinitCarTire")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.wc.infeinidi.WcInfinitCarTire");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void n3() {
        Intent intent = new Intent("com.syu.cancle_tts");
        intent.setPackage("com.syu.voice");
        App.c().startService(intent);
    }
}
