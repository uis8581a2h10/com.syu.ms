package k0;

import android.content.pm.PackageManager;
import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class ed extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4747c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4754j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4748d = 255;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4749e = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4755k = 255;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[][] f4756l = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 2}, new int[]{11, 2}, new int[]{12, 2}, new int[]{15, 29}, new int[]{23, 1}, new int[]{80, -1}, new int[]{129, 7}, new int[]{130, 8}, new int[]{131, 3}, new int[]{132, 4}, new int[]{137, 29}, new int[]{138, 6}, new int[]{139, 55}, new int[]{140, 21}, new int[]{141, 1}, new int[]{13, 3}, new int[]{14, 4}, new int[]{23, 1}, new int[]{193, 25}, new int[]{194, 3}, new int[]{195, 4}, new int[]{196, 29}, new int[]{197, 73}, new int[]{198, 6}, new int[]{199, 21}, new int[]{200, 54}, new int[]{201, 12}, new int[]{202, 40}, new int[]{203, 41}, new int[]{204, 42}, new int[]{205, 43}, new int[]{206, 44}, new int[]{207, 45}, new int[]{208, 36}, new int[]{209, 1}, new int[]{210, 1}, new int[]{211, 56}, new int[]{212, 38}, new int[]{213, 6}, new int[]{214, 38}, new int[]{215, 7}, new int[]{216, 8}, new int[]{217, 3}, new int[]{218, 4}, new int[]{219, 32}, new int[]{220, 33}, new int[]{221, 32}, new int[]{222, 33}, new int[]{223, 53}, new int[]{224, 1}, new int[]{225, 29}, new int[]{226, 77}, new int[]{227, 21}, new int[]{228, 54}, new int[]{229, 1}, new int[]{230, 73}, new int[]{231, 55}, new int[]{232, 18}, new int[]{233, 78}, new int[]{234, 29}, new int[]{235, 5}, new int[]{236, 2}, new int[]{237, 54}, new int[]{238, 1}, new int[]{239, 5}, new int[]{240, 76}, new int[]{i.a.Theme_actionModeShareDrawable, 25}, new int[]{i.a.Theme_actionModeFindDrawable, 78}, new int[]{i.a.Theme_actionModeWebSearchDrawable, 21}, new int[]{i.a.Theme_actionModePopupWindowStyle, 26}, new int[]{i.a.Theme_preferenceFragmentStyle, 18}, new int[]{i.a.Theme_preferencePanelStyle, 64}, new int[]{i.a.Theme_preferenceHeaderPanelStyle, 55}, new int[]{248, 18}, new int[]{249, 2}, new int[]{250, 73}, new int[]{251, 1}, new int[]{252, 5}, new int[]{i.a.Theme_dialogTitleDecorLayout, 54}, new int[]{254, 1}, new int[]{255, 13}, new int[]{256, 33}, new int[]{257, 32}, new int[]{259, 2}, new int[]{261, 7}, new int[]{262, 8}};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[][] f4757m = {new int[]{1, 25}, new int[]{2, 3}, new int[]{3, 4}, new int[]{4, 29}, new int[]{5, 73}, new int[]{6, 6}, new int[]{7, 21}, new int[]{8, 54}, new int[]{9, 12}, new int[]{10, 40}, new int[]{11, 41}, new int[]{12, 42}, new int[]{13, 43}, new int[]{14, 44}, new int[]{15, 45}, new int[]{16, 36}, new int[]{17, 1}, new int[]{18, 1}, new int[]{19, 56}, new int[]{20, 38}, new int[]{21, 6}, new int[]{22, 38}, new int[]{23, 7}, new int[]{24, 8}, new int[]{25, 3}, new int[]{26, 4}, new int[]{27, 32}, new int[]{28, 33}, new int[]{29, 32}, new int[]{30, 33}, new int[]{31, 53}, new int[]{32, 1}, new int[]{33, 29}, new int[]{34, 77}, new int[]{35, 21}, new int[]{36, 54}, new int[]{37, 1}, new int[]{38, 73}, new int[]{39, 55}, new int[]{40, 18}, new int[]{41, 78}, new int[]{42, 29}, new int[]{43, 5}, new int[]{44, 2}, new int[]{45, 54}, new int[]{46, 1}, new int[]{47, 5}, new int[]{48, 76}, new int[]{49, 25}, new int[]{50, 78}, new int[]{51, 21}, new int[]{52, 26}, new int[]{53, 18}, new int[]{54, 64}, new int[]{55, 55}, new int[]{56, 18}, new int[]{57, 2}, new int[]{58, 73}, new int[]{59, 1}, new int[]{60, 5}, new int[]{61, 54}, new int[]{62, 1}, new int[]{63, 13}, new int[]{64, 33}, new int[]{65, 32}, new int[]{67, 2}, new int[]{69, 7}, new int[]{70, 8}, new int[]{93, 25}, new int[]{94, 64}};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4758n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4759o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4760p = 15;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public o1.g0 f4761q = new o1.g0(getClass().getSimpleName(), 30);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f4762r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4763s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f4764t = new b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f4765u = new c();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f4766v = new d();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Runnable f4767w = new e();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Runnable f4768x = new f();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f4769y = new g();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Runnable f4770z = new h();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ed.this.a3();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ed edVar = ed.this;
            edVar.f4758n = 0;
            edVar.f4759o = 0;
            l0.b0.b(edVar.f4765u);
            ed.this.f4763s = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ed edVar = ed.this;
            int i2 = edVar.f4763s - 1;
            edVar.f4763s = i2;
            if (i2 <= 0) {
                l0.b0.p0(edVar.f4765u);
                ed.this.f4763s = 5;
            }
            if (u0.b.f17301a0 == 1) {
                switch (pt.f9195c) {
                    case 0:
                    case 14:
                        edVar.j3(19);
                        break;
                    case 1:
                        z.k.s(227, 2, 36, 1, 32);
                        break;
                    case 3:
                        edVar.j3(8);
                        break;
                    case 5:
                        edVar.j3(9);
                        z.k.s(227, 2, 36, 12, 2);
                        break;
                    case 6:
                        edVar.j3(10);
                        z.k.s(227, 2, 36, 2, 32);
                        break;
                    case 7:
                        edVar.j3(16);
                        break;
                    case 8:
                        edVar.j3(11);
                        break;
                    case 9:
                        edVar.j3(12);
                        break;
                    case 10:
                        z.k.s(227, 3, 106, 5, 1, 135);
                        break;
                    case 11:
                        z.k.s(227, 2, 36, 12, 1);
                        break;
                    case 12:
                        z.k.s(227, 2, 36, 2, 38);
                        break;
                    case 13:
                        z.k.s(227, 2, 36, 8, 15);
                        break;
                    case 15:
                    case 32:
                        edVar.j3(20);
                        break;
                    case 16:
                        z.k.s(227, 2, 36, 3, 40);
                        break;
                    case 17:
                        z.k.s(227, 2, 36, 1, 39);
                        break;
                    case 19:
                        z.k.s(227, 2, 36, 5, 12);
                        break;
                    case 20:
                        z.k.s(227, 2, 36, 6, 12);
                        break;
                    case 21:
                        z.k.s(227, 2, 36, 7, 38);
                        break;
                    case 23:
                        z.k.s(227, 2, 36, 8, 38);
                        break;
                    case 25:
                        z.k.s(227, 2, 36, 21, 53);
                        break;
                    case 27:
                        z.k.s(227, 2, 36, 3, 40);
                        break;
                    case 28:
                        edVar.j3(22);
                        break;
                    case 29:
                    case 30:
                        edVar.j3(23);
                        break;
                    case 31:
                        z.k.s(227, 2, 36, 8, 12);
                        break;
                    case 37:
                        z.k.s(227, 2, 36, 9, 38);
                        break;
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 8) {
                ed.this.i3((byte) -110, u0.b.l3);
            } else {
                ed.this.i3((byte) -110, " ");
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 8) {
                ed.this.i3((byte) -109, u0.b.n3);
            } else {
                ed.this.i3((byte) -109, " ");
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 2, -116, 3, (y0.f.f18032c * 30) / 36);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 10, -53, 0, time.hour, time.minute, 0, 0, DateFormat.is24HourFormat(App.c()) ? 1 : 0, time.year + DrmManagerClient.ERROR_UNKNOWN, time.month + 1, time.monthDay, 0);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            double d2 = u0.b.e2;
            double d3 = u0.b.f2;
            z.k.s(227, 13, PackageManager.INSTALL_FAILED_USER_RESTRICTED, 0, (int) u0.b.e2, (int) ((d2 * 60.0d) % 60.0d), (int) ((d2 * 6000.0d) % 100.0d), (int) ((d2 * 600000.0d) % 100.0d), 0, (int) u0.b.f2, (int) ((d3 * 60.0d) % 60.0d), (int) ((6000.0d * d3) % 100.0d), (int) ((d3 * 600000.0d) % 100.0d), 0, 0);
        }
    }

    public static int b3() {
        int i2 = 3;
        switch (u0.b.D) {
            case 0:
            case 2:
            case 5:
            case 6:
                i2 = 12;
                break;
            case 1:
                int i3 = w0.d.f17791h;
                if (i3 - 65536 == 0) {
                    i2 = 1;
                } else if (1 == i3 - 65536) {
                    i2 = 2;
                } else if (2 != i3 - 65536) {
                    if (i3 + 0 != 0) {
                        i2 = 1 != i3 - 0 ? 0 : 5;
                    } else {
                        i2 = 4;
                    }
                }
                break;
            case 3:
                i2 = 133;
                break;
            case 4:
                int i4 = o0.e.H;
                if (i4 == 1) {
                    i2 = 13;
                } else if (i4 != 2) {
                    i2 = i4 != 3 ? 0 : 13;
                } else {
                    i2 = 25;
                }
                break;
            case 7:
                i2 = 22;
                break;
            case 8:
            case 10:
                i2 = 13;
                break;
            case 9:
            default:
                i2 = 0;
                break;
        }
        if (u0.b.f17342o == 1) {
            return 16;
        }
        if (u0.b.f17315f == 0) {
            return 0;
        }
        return i2;
    }

    public static int c3() {
        int i2 = 3;
        switch (u0.b.D) {
            case 0:
                i2 = 9;
                break;
            case 1:
                int i3 = w0.d.f17791h;
                if (i3 - 65536 == 0) {
                    i2 = 1;
                } else if (1 == i3 - 65536) {
                    i2 = 2;
                } else if (2 != i3 - 65536) {
                    if (i3 + 0 != 0) {
                        i2 = 1 != i3 - 0 ? 0 : 5;
                    } else {
                        i2 = 4;
                    }
                }
                break;
            case 2:
            case 3:
                i2 = 10;
                break;
            case 4:
                int i4 = o0.e.H;
                if (i4 != 1) {
                    i2 = (i4 != 2 && i4 != 3) ? 0 : 13;
                } else {
                    i2 = 7;
                }
                break;
            case 5:
                i2 = 12;
                break;
            case 6:
                i2 = 8;
                break;
            case 7:
                i2 = 11;
                break;
            case 8:
            case 10:
                i2 = 13;
                break;
            case 9:
            default:
                i2 = 0;
                break;
        }
        if (u0.b.f17342o == 1) {
            return 16;
        }
        if (u0.b.f17315f == 0) {
            return 0;
        }
        return i2;
    }

    public static int d3(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 != 2) {
            return i2 != 3 ? 15 : 7;
        }
        return 4;
    }

    public static int e3(int i2) {
        switch (i2) {
            case 1:
                return 0;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            default:
                return 15;
        }
    }

    public static int f3(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 2;
        }
        if (i2 != 3) {
            return i2 != 4 ? 15 : 8;
        }
        return 5;
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f4764t, 1);
        st.A(this.f4769y);
        int i2 = pt.f9195c;
        if (i2 != 0 && i2 != 10 && i2 != 25 && i2 != 32 && i2 != 38 && i2 != 14 && i2 != 15) {
            switch (i2) {
                case 28:
                case 29:
                case 30:
                    w0.e.f17810a.a(this.f4762r, 1);
                    w0.e.f17814e.a(this.f4762r, 1);
                    u0.c.f17369a.a(this.f4762r, 1);
                    break;
            }
        } else {
            w0.e.f17810a.a(this.f4762r, 1);
            w0.e.f17814e.a(this.f4762r, 1);
            u0.c.f17369a.a(this.f4762r, 1);
        }
        switch (pt.f9195c) {
            case 0:
                ot otVar = this.f8513a;
                otVar.f8829f = 0;
                otVar.f8830g = 0;
                otVar.f8828e = 1;
                otVar.f8838o = 1;
                break;
            case 1:
                ot otVar2 = this.f8513a;
                otVar2.f8824a = new String[]{"com.syu.canbus"};
                otVar2.f8828e = 1;
                otVar2.f8838o = 1;
                break;
            case 3:
                ot otVar3 = this.f8513a;
                otVar3.f8829f = 1;
                otVar3.f8830g = 1;
                otVar3.f8838o = 1;
                break;
            case 5:
                ot otVar4 = this.f8513a;
                otVar4.f8828e = 1;
                otVar4.f8838o = 1;
                break;
            case 6:
                ot otVar5 = this.f8513a;
                otVar5.f8824a = new String[]{"com.syu.canbus"};
                otVar5.f8829f = 1;
                otVar5.f8828e = 1;
                otVar5.f8830g = 1;
                otVar5.f8838o = 1;
                break;
            case 7:
                ot otVar6 = this.f8513a;
                otVar6.f8824a = new String[]{"com.syu.canbus"};
                otVar6.f8828e = 1;
                otVar6.f8829f = 1;
                otVar6.f8832i = 1;
                otVar6.f8838o = 1;
                break;
            case 8:
                ot otVar7 = this.f8513a;
                otVar7.f8824a = new String[]{"com.syu.canbus"};
                otVar7.f8829f = 1;
                otVar7.f8830g = 1;
                otVar7.f8828e = 1;
                otVar7.f8838o = 1;
                break;
            case 9:
                ot otVar8 = this.f8513a;
                otVar8.f8831h = 1;
                otVar8.f8838o = 1;
                break;
            case 10:
                ot otVar9 = this.f8513a;
                otVar9.f8824a = new String[]{"com.syu.canbus"};
                otVar9.f8828e = 1;
                otVar9.f8838o = 1;
                this.f4761q.a();
                y0.g.f18089d.a(this.f4768x, 1);
                break;
            case 11:
                ot otVar10 = this.f8513a;
                otVar10.f8824a = new String[]{"com.syu.canbus"};
                otVar10.f8828e = 1;
                otVar10.f8829f = 1;
                otVar10.f8832i = 1;
                otVar10.f8838o = 1;
                break;
            case 12:
                ot otVar11 = this.f8513a;
                otVar11.f8828e = 1;
                otVar11.f8829f = 1;
                otVar11.f8838o = 1;
                break;
            case 13:
                ot otVar12 = this.f8513a;
                otVar12.f8824a = null;
                otVar12.f8828e = 1;
                otVar12.f8829f = 1;
                otVar12.f8832i = 1;
                otVar12.f8838o = 1;
                break;
            case 14:
                ot otVar13 = this.f8513a;
                otVar13.f8824a = new String[]{"com.syu.canbus"};
                otVar13.f8829f = 1;
                otVar13.f8830g = 1;
                otVar13.f8828e = 1;
                otVar13.f8838o = 1;
                otVar13.f8832i = 1;
                y0.g.f18089d.a(this.f4768x, 1);
                break;
            case 15:
            case 32:
            case 38:
                ot otVar14 = this.f8513a;
                otVar14.f8824a = new String[]{"com.syu.canbus"};
                otVar14.f8828e = 1;
                otVar14.f8829f = 1;
                otVar14.f8830g = 1;
                otVar14.f8832i = 1;
                otVar14.f8838o = 1;
                y0.g.f18089d.a(this.f4768x, 1);
                break;
            case 16:
                ot otVar15 = this.f8513a;
                otVar15.f8824a = null;
                otVar15.f8828e = 1;
                otVar15.f8829f = 0;
                otVar15.f8830g = 0;
                otVar15.f8838o = 1;
                break;
            case 17:
                ot otVar16 = this.f8513a;
                otVar16.f8824a = null;
                otVar16.f8828e = 1;
                otVar16.f8829f = 1;
                otVar16.f8830g = 0;
                otVar16.f8838o = 1;
                break;
            case 18:
                ot otVar17 = this.f8513a;
                otVar17.f8824a = null;
                otVar17.f8828e = 1;
                otVar17.f8838o = 1;
                break;
            case 19:
                ot otVar18 = this.f8513a;
                otVar18.f8824a = null;
                otVar18.f8828e = 1;
                otVar18.f8829f = 1;
                otVar18.f8830g = 0;
                otVar18.f8838o = 1;
                break;
            case 20:
                ot otVar19 = this.f8513a;
                otVar19.f8824a = new String[]{"com.syu.canbus"};
                otVar19.f8828e = 1;
                otVar19.f8829f = 1;
                otVar19.f8832i = 1;
                otVar19.f8830g = 0;
                otVar19.f8838o = 1;
                break;
            case 21:
            case 23:
            case 37:
                ot otVar20 = this.f8513a;
                otVar20.f8824a = new String[]{"com.syu.canbus"};
                otVar20.f8829f = 1;
                otVar20.f8830g = 0;
                otVar20.f8832i = 1;
                otVar20.f8838o = 1;
                break;
            case 24:
                ot otVar21 = this.f8513a;
                otVar21.f8824a = null;
                otVar21.f8828e = 1;
                otVar21.f8829f = 1;
                otVar21.f8838o = 1;
                break;
            case 25:
                ot otVar22 = this.f8513a;
                otVar22.f8824a = new String[]{"com.syu.canbus"};
                otVar22.f8829f = 0;
                otVar22.f8830g = 0;
                otVar22.f8832i = 0;
                otVar22.f8838o = 0;
                break;
            case 27:
                ot otVar23 = this.f8513a;
                otVar23.f8824a = new String[]{"com.syu.canbus"};
                otVar23.f8828e = 1;
                otVar23.f8829f = 1;
                otVar23.f8830g = 0;
                otVar23.f8838o = 1;
                st.A(this.f4770z);
                break;
            case 28:
                ot otVar24 = this.f8513a;
                otVar24.f8824a = new String[]{"com.syu.canbus"};
                otVar24.f8828e = 1;
                otVar24.f8829f = 1;
                otVar24.f8830g = 1;
                otVar24.f8832i = 1;
                otVar24.f8838o = 1;
                y0.g.f18089d.a(this.f4768x, 1);
                u0.c.f17383o.a(this.f4766v, 1);
                u0.c.f17385q.a(this.f4767w, 1);
                break;
            case 29:
            case 30:
                ot otVar25 = this.f8513a;
                otVar25.f8824a = new String[]{"com.syu.canbus"};
                otVar25.f8828e = 1;
                otVar25.f8829f = 1;
                otVar25.f8830g = 1;
                otVar25.f8832i = 1;
                otVar25.f8837n = 1;
                otVar25.f8838o = 1;
                y0.g.f18089d.a(this.f4768x, 1);
                u0.c.f17383o.a(this.f4766v, 1);
                u0.c.f17385q.a(this.f4767w, 1);
                break;
            case 31:
                ot otVar26 = this.f8513a;
                otVar26.f8824a = new String[]{"com.syu.canbus"};
                otVar26.f8828e = 1;
                otVar26.f8829f = 1;
                otVar26.f8832i = 1;
                otVar26.f8830g = 0;
                otVar26.f8838o = 1;
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:277:0x070e  */
    /* JADX WARN: Code duplicated, block: B:77:0x033d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0403  */
    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int[][] iArr;
        byte b2;
        int[][] iArr2;
        int[][] iArr3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        byte b3 = bArr[i2 + 1];
        if (b3 == -121) {
            byte b4 = bArr[i2 + 2];
            byte b5 = bArr[i2 + 3];
            byte b6 = bArr[i2 + 4];
            byte b7 = bArr[i2 + 5];
            byte b8 = bArr[i2 + 6];
            byte b9 = bArr[i2 + 7];
            int i12 = bArr[i2 + 8] & 255;
            int i13 = bArr[i2 + 9] & 255;
            st.z0(129, (b4 >> 7) & 1);
            st.z0(130, (b6 >> 7) & 1);
            st.z0(131, (b6 >> 5) & 3);
            st.z0(133, (((b4 >> 6) & 1) << 8) | ((b6 >> 4) & 1));
            st.z0(134, (((b4 >> 5) & 1) << 8) | ((b6 >> 3) & 1));
            st.z0(135, (((b4 >> 4) & 1) << 8) | ((b6 >> 2) & 1));
            st.z0(136, (((b4 >> 3) & 1) << 8) | ((b6 >> 1) & 1));
            st.z0(137, ((b6 >> 0) & 1) | (((b4 >> 2) & 1) << 8));
            st.z0(138, (((b4 >> 1) & 1) << 8) | ((b7 >> 6) & 3));
            st.z0(139, (((b4 >> 0) & 1) << 8) | (b7 & 31));
            st.z0(140, (((b5 >> 7) & 1) << 8) | ((b8 >> 4) & 15));
            st.z0(146, (((b5 >> 6) & 1) << 8) | ((b8 >> 3) & 1));
            st.z0(147, (((b5 >> 5) & 1) << 8) | ((b8 >> 2) & 1));
            st.z0(148, (((b5 >> 4) & 1) << 8) | ((b8 >> 1) & 1));
            st.z0(165, (((b5 >> 3) & 1) << 8) | ((b8 >> 0) & 1));
            st.z0(166, (((b5 >> 2) & 1) << 8) | ((b9 >> 7) & 1));
            st.z0(167, (((b5 >> 1) & 1) << 8) | ((b9 >> 5) & 3));
            st.z0(172, (b9 >> 4) & 1);
            st.z0(173, (b9 >> 3) & 1);
            st.z0(168, (((i13 >> 7) & 1) << 8) | ((i12 >> 6) & 3));
            st.z0(169, (((i13 >> 6) & 1) << 8) | ((i12 >> 4) & 3));
            st.z0(170, (((i13 >> 5) & 1) << 8) | ((i12 >> 3) & 1));
            st.z0(171, (((i13 >> 4) & 1) << 8) | ((i12 >> 2) & 1));
            return;
        }
        if (b3 == -24) {
            if (pt.f9195c == 24 || !pt.a() || st.l0()) {
                return;
            }
            if (bArr[i2 + 5] != 0) {
                st.a(1);
                return;
            } else {
                st.a(0);
                return;
            }
        }
        if (b3 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b3 == 65) {
            if (pt.a()) {
                i4 = 25;
            } else {
                i4 = 25;
                if (pt.f9195c != 25) {
                    return;
                }
            }
            int i14 = pt.f9195c;
            if (i14 == 0 || i14 == 10 || i14 == 8 || i14 == 13 || i14 == 14 || i14 == i4 || i14 == 29 || i14 == 30 || i14 == 31) {
                u0.d.R2(d3(bArr[i2 + 2] & 255));
                u0.d.S2(d3(bArr[i2 + 3] & 255));
                u0.d.T2(d3(bArr[i2 + 4] & 255));
                u0.d.U2(d3(bArr[i2 + 5] & 255));
                u0.d.D2(d3(bArr[i2 + 6] & 255));
                u0.d.E2(d3(bArr[i2 + 7] & 255));
                u0.d.F2(d3(bArr[i2 + 8] & 255));
                u0.d.G2(d3(bArr[i2 + 9] & 255));
                return;
            }
            if (i14 == 12 || i14 == 17) {
                u0.d.R2(e3(bArr[i2 + 2] & 255));
                u0.d.S2(e3(bArr[i2 + 3] & 255));
                u0.d.T2(e3(bArr[i2 + 4] & 255));
                u0.d.U2(e3(bArr[i2 + 5] & 255));
                return;
            }
            if (i14 == 15 || i14 == 28 || i14 == 32 || i14 == 38) {
                u0.d.R2(d3(bArr[i2 + 2] & 255));
                u0.d.S2(d3(bArr[i2 + 3] & 255));
                u0.d.T2(d3(bArr[i2 + 4] & 255));
                u0.d.U2(d3(bArr[i2 + 5] & 255));
                u0.d.D2(d3(bArr[i2 + 6] & 255));
                u0.d.E2(d3(bArr[i2 + 7] & 255));
                u0.d.F2(d3(bArr[i2 + 8] & 255));
                u0.d.G2(d3(bArr[i2 + 9] & 255));
                return;
            }
            if (i14 == 16 || i14 == 27) {
                u0.d.R2(d3(bArr[i2 + 2] & 255));
                u0.d.S2(d3(bArr[i2 + 3] & 255));
                u0.d.T2(d3(bArr[i2 + 4] & 255));
                u0.d.U2(d3(bArr[i2 + 5] & 255));
                return;
            }
            if (i14 != 18) {
                if (i14 == 24) {
                    u0.d.R2(f3(bArr[i2 + 2] & 255));
                    u0.d.S2(f3(bArr[i2 + 3] & 255));
                    u0.d.T2(f3(bArr[i2 + 4] & 255));
                    u0.d.U2(f3(bArr[i2 + 5] & 255));
                    int i15 = i2 + 6;
                    u0.d.D2(f3(bArr[i15] & 255));
                    u0.d.E2(f3(bArr[i15] & 255));
                    int i16 = i2 + 9;
                    u0.d.F2(f3(bArr[i16] & 255));
                    u0.d.G2(f3(bArr[i16] & 255));
                    return;
                }
                return;
            }
            u0.d.R2(f3(bArr[i2 + 2] & 255));
            u0.d.S2(f3(bArr[i2 + 3] & 255));
            u0.d.T2(f3(bArr[i2 + 4] & 255));
            u0.d.U2(f3(bArr[i2 + 5] & 255));
            int i17 = i2 + 6;
            int i18 = bArr[i17] & 255;
            int i19 = bArr[i17] & 255;
            int i20 = i2 + 9;
            int i21 = bArr[i20] & 255;
            int i22 = bArr[i20] & 255;
            if (l0.c0.f13057g != i18 || l0.c0.f13058h != i19 || l0.c0.f13059i != i21 || l0.c0.f13060j != i22) {
                l0.c0.f13057g = i18;
                l0.c0.f13058h = i19;
                l0.c0.f13059i = i21;
                l0.c0.f13060j = i22;
                if (u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
            }
            u0.d.D2(f3(bArr[i17] & 255));
            u0.d.E2(f3(bArr[i17] & 255));
            u0.d.F2(f3(bArr[i20] & 255));
            u0.d.G2(f3(bArr[i20] & 255));
            return;
        }
        if (b3 == 97) {
            int i23 = i2 + 2;
            int i24 = i2 + 7;
            st.z0(149, (((bArr[i23] >> 7) & 1) << 8) | ((bArr[i24] >> 6) & 3));
            st.z0(150, (((bArr[i23] >> 6) & 1) << 8) | ((bArr[i24] >> 5) & 1));
            st.z0(151, (((bArr[i23] >> 5) & 1) << 8) | ((bArr[i24] >> 3) & 3));
            st.z0(152, (((bArr[i23] >> 4) & 1) << 8) | ((bArr[i24] >> 2) & 1));
            st.z0(153, (((bArr[i23] >> 3) & 1) << 8) | ((bArr[i24] >> 1) & 1));
            int i25 = i2 + 3;
            int i26 = i2 + 8;
            st.z0(154, (((bArr[i25] >> 7) & 1) << 8) | ((bArr[i26] >> 7) & 1));
            st.z0(155, (((bArr[i25] >> 6) & 1) << 8) | ((bArr[i26] >> 6) & 1));
            st.z0(156, (((bArr[i25] >> 5) & 1) << 8) | ((bArr[i26] >> 5) & 1));
            st.z0(157, (((bArr[i25] >> 4) & 1) << 8) | ((bArr[i26] >> 4) & 1));
            int i27 = i2 + 4;
            int i28 = i2 + 9;
            st.z0(158, (((bArr[i27] >> 7) & 1) << 8) | ((bArr[i28] >> 7) & 1));
            st.z0(159, (((bArr[i27] >> 6) & 1) << 8) | ((bArr[i28] >> 6) & 1));
            st.z0(160, (((bArr[i27] >> 5) & 1) << 8) | ((bArr[i28] >> 5) & 1));
            st.z0(161, (((bArr[i27] >> 4) & 1) << 8) | ((bArr[i28] >> 4) & 1));
            st.z0(161, (((bArr[i27] >> 4) & 1) << 8) | ((bArr[i28] >> 4) & 1));
            int i29 = i2 + 5;
            int i30 = i2 + 10;
            st.z0(162, (((bArr[i29] >> 7) & 1) << 8) | ((bArr[i30] >> 7) & 1));
            st.z0(163, (((bArr[i29] >> 6) & 1) << 8) | ((bArr[i30] >> 6) & 1));
            st.z0(164, ((bArr[i30] >> 5) & 1) | (((bArr[i29] >> 5) & 1) << 8));
            return;
        }
        if (b3 == 114) {
            int i31 = i2 + 4;
            if ((bArr[i31] & 255) != 0) {
                st.z0(145, bArr[i31] & 255);
                return;
            }
            return;
        }
        if (b3 == 116) {
            if (pt.a()) {
                this.f4754j = (bArr[i2 + 2] & 255) | 128;
                int i32 = 0;
                while (true) {
                    iArr = this.f4756l;
                    if (i32 >= iArr.length) {
                        break;
                    }
                    int i33 = this.f4754j;
                    if (i33 == iArr[i32][0]) {
                        if (i33 == 0) {
                            break;
                        }
                        this.f4755k = i32;
                        break;
                    }
                    i32++;
                }
                if (this.f4754j != 128) {
                    if (i32 < iArr.length) {
                        l0.b0.l0(iArr[i32][1], 0);
                    }
                    b2 = 255;
                } else {
                    int i34 = this.f4755k;
                    if (i34 < iArr.length) {
                        b2 = 255;
                        if (i34 != 255) {
                            l0.b0.l0(iArr[i34][1], 1);
                        }
                    } else {
                        b2 = 255;
                    }
                    this.f4755k = b2;
                }
                int i35 = i2 + 3;
                int i36 = bArr[i35] & b2;
                int i37 = this.f4747c;
                if (i36 != i37) {
                    if (i37 == 0 && (bArr[i35] & b2) == b2) {
                        u0.d.B1();
                    } else if ((bArr[i35] & b2) != 0 && (bArr[i35] & b2) <= i37) {
                        u0.d.B1();
                    } else {
                        u0.d.I1();
                    }
                }
                this.f4747c = bArr[i35] & b2;
                return;
            }
            return;
        }
        if (b3 == 17) {
            int i38 = i2 + 4;
            if (bArr[i38] == 57) {
                if (this.f4746b == 1 && bArr[i2 + 5] == 0) {
                    if (o1.u.T(a.b.O)) {
                        st.f();
                    } else {
                        st.t();
                    }
                }
                this.f4746b = bArr[i2 + 5];
            }
            if (pt.a()) {
                byte b10 = bArr[i38];
                byte b11 = bArr[i2 + 5];
                this.f4751g = b10 & 255;
                int i39 = 0;
                while (true) {
                    iArr2 = this.f4756l;
                    if (i39 >= iArr2.length) {
                        break;
                    }
                    int i40 = this.f4751g;
                    if (i40 == iArr2[i39][0]) {
                        if (i40 == 0) {
                            break;
                        }
                        this.f4750f = i39;
                        break;
                    }
                    i39++;
                }
                int i41 = this.f4751g;
                if (i41 != 5) {
                    if (i41 != 80) {
                        if ((b11 & 255) == 0) {
                            int i42 = this.f4750f;
                            if (i42 < iArr2.length && i42 != 255) {
                                l0.b0.l0(iArr2[i42][1], 1);
                            }
                            this.f4750f = 255;
                        } else if (i39 < iArr2.length) {
                            l0.b0.l0(iArr2[i39][1], 0);
                        }
                    } else if ((b11 & 255) == 1) {
                        if (u0.b.f17342o == 1) {
                            st.a(0);
                        } else {
                            st.a(1);
                        }
                    }
                } else if ((b11 & 255) == 1) {
                    if (pt.f9195c == 37) {
                        int i43 = h0.c.E;
                        if (i43 == 3 || i43 == 5) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        } else {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                        }
                    } else {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                    }
                }
            }
            int i44 = pt.f9195c;
            if (i44 != 0 && i44 != 8 && i44 != 10 && i44 != 25 && i44 != 32 && i44 != 38 && i44 != 14 && i44 != 15) {
                switch (i44) {
                    case 28:
                    case 29:
                    case 30:
                        st.i(bArr[i2 + 9], bArr[i2 + 8], true, 10000);
                        break;
                    default:
                        st.i(bArr[i2 + 9], bArr[i2 + 8], true, 540);
                        break;
                }
            } else {
                st.i(bArr[i2 + 9], bArr[i2 + 8], true, 10000);
            }
            int i45 = pt.f9195c;
            if (i45 == 21 || i45 == 23 || i45 == 37) {
                byte b12 = bArr[i2 + 6];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b12 >> 7) & 1);
                    st.z0(2, (b12 >> 6) & 1);
                } else {
                    st.z0(1, (b12 >> 6) & 1);
                    st.z0(2, (b12 >> 7) & 1);
                }
                st.z0(3, (b12 >> 4) & 1);
                st.z0(4, (b12 >> 5) & 1);
                st.z0(5, (b12 >> 3) & 1);
                st.z0(0, (b12 >> 2) & 1);
                return;
            }
            return;
        }
        if (b3 == 18) {
            byte b13 = bArr[i2 + 4];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b13 >> 6) & 1);
                st.z0(2, (b13 >> 7) & 1);
            } else {
                st.z0(1, (b13 >> 7) & 1);
                st.z0(2, (b13 >> 6) & 1);
            }
            st.z0(3, (b13 >> 5) & 1);
            st.z0(4, (b13 >> 4) & 1);
            st.z0(5, (b13 >> 3) & 1);
            return;
        }
        if (b3 == 33) {
            if (pt.a()) {
                this.f4752h = bArr[i2 + 2] & 255;
                byte b14 = bArr[i2 + 3];
                int i46 = 0;
                while (true) {
                    iArr3 = this.f4757m;
                    if (i46 >= iArr3.length) {
                        break;
                    }
                    int i47 = this.f4752h;
                    if (i47 == iArr3[i46][0]) {
                        if (i47 == 0) {
                            break;
                        }
                        this.f4753i = i46;
                        break;
                    }
                    i46++;
                }
                int i48 = this.f4752h;
                if (i48 == 32) {
                    if ((b14 & 255) == 1) {
                        l0.b0.l0(1, 0);
                        l0.b0.l0(1, 1);
                        return;
                    }
                    return;
                }
                if (i48 != 37) {
                    if ((b14 & 255) != 0) {
                        if (i46 < iArr3.length) {
                            l0.b0.l0(iArr3[i46][1], 0);
                            return;
                        }
                        return;
                    }
                    int i49 = this.f4753i;
                    if (i49 < iArr3.length) {
                        i5 = 255;
                        if (i49 != 255) {
                            l0.b0.l0(iArr3[i49][1], 1);
                        }
                    } else {
                        i5 = 255;
                    }
                    this.f4753i = i5;
                    return;
                }
                int i50 = pt.f9195c;
                if (i50 == 32 || i50 == 38) {
                    if ((b14 & 255) == 1) {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                        return;
                    }
                    return;
                }
                if ((b14 & 255) == 1) {
                    l0.b0.l0(1, 0);
                    l0.b0.l0(1, 1);
                    return;
                }
                return;
            }
            return;
        }
        if (b3 == 34) {
            if (pt.a()) {
                byte b15 = bArr[i2 + 2];
                byte b16 = bArr[i2 + 3];
                if (b15 == 1) {
                    int i51 = this.f4758n;
                    if (b16 != i51) {
                        if (b16 > i51) {
                            for (int i52 = 0; i52 < b16 - this.f4758n; i52++) {
                                l0.b0.l0(7, 0);
                            }
                            l0.b0.l0(7, 1);
                        } else if (b16 < i51) {
                            for (int i53 = 0; i53 < this.f4758n - b16; i53++) {
                                l0.b0.l0(8, 0);
                            }
                            l0.b0.l0(8, 1);
                        }
                        this.f4758n = b16;
                        return;
                    }
                    return;
                }
                if ((b15 == 2 || b15 == 3 || b15 == 4 || b15 == 5) && b16 != (i6 = this.f4759o)) {
                    if (b16 > i6) {
                        for (int i54 = 0; i54 < b16 - this.f4759o; i54++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                    } else if (b16 < i6) {
                        for (int i55 = 0; i55 < this.f4759o - b16; i55++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                    }
                    this.f4759o = b16;
                    return;
                }
                return;
            }
            return;
        }
        if (b3 != 49) {
            if (b3 == 50) {
                int i56 = i2 + 4;
                int i57 = i2 + 5;
                st.z0(120, ((bArr[i56] << 8) & 65535) | (bArr[i57] & 255));
                st.z0(1032, ((bArr[i56] << 8) & 65280) | (bArr[i57] & 255));
                st.z0(1031, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                byte b17 = bArr[i2 + 9];
                if (b17 < 0 || b17 > 100) {
                    b17 = -1;
                }
                st.z0(121, b17);
                return;
            }
            if (b3 != 72) {
                if (b3 == 73) {
                    byte b18 = bArr[i2 + 2];
                    byte b19 = bArr[i2 + 3];
                    byte b20 = bArr[i2 + 5];
                    byte b21 = bArr[i2 + 7];
                    byte b22 = bArr[i2 + 9];
                    st.z0(119, b18);
                    st.z0(107, b19);
                    st.z0(110, b20);
                    st.z0(113, b21);
                    st.z0(116, b22);
                    return;
                }
                switch (b3) {
                    case 54:
                        byte b23 = bArr[i2 + 2];
                        byte b24 = bArr[i2 + 3];
                        st.z0(122, (b23 >> 7) & 1);
                        st.z0(123, (b23 >> 6) & 1);
                        st.z0(124, (b23 >> 5) & 1);
                        st.z0(125, (b23 >> 4) & 1);
                        st.z0(126, (b24 >> 7) & 1);
                        st.z0(127, (b24 >> 6) & 1);
                        st.z0(128, (b24 >> 3) & 1);
                        break;
                    case 55:
                        byte b25 = bArr[i2 + 2];
                        byte b26 = bArr[i2 + 3];
                        byte b27 = bArr[i2 + 4];
                        byte b28 = bArr[i2 + 5];
                        int i58 = b26 & 255;
                        if (i58 == 0) {
                            int i59 = b25 & 255;
                            if (i59 < 4) {
                                st.z0(i59 + 103, ((b28 & 255) | (b27 << 8)) & 65535);
                            }
                            break;
                        } else if (i58 == 1) {
                            int i60 = b25 & 255;
                            if (i60 < 4) {
                                st.z0(i60 + 99, ((b28 & 255) | (b27 << 8)) & 65535);
                            }
                            break;
                        } else if (i58 == 2 && (i11 = b25 & 255) < 4) {
                            st.z0(i11 + 141, b28 & 255);
                            break;
                        }
                        break;
                    case 57:
                        byte b29 = bArr[i2 + 2];
                        byte b30 = bArr[i2 + 3];
                        st.z0(107, (b29 >> 7) & 1);
                        st.z0(108, (b29 >> 6) & 1);
                        st.z0(109, (b29 >> 5) & 1);
                        st.z0(110, (b29 >> 4) & 1);
                        st.z0(112, (b29 >> 3) & 1);
                        st.z0(111, (b29 >> 2) & 1);
                        st.z0(116, (b30 >> 7) & 1);
                        st.z0(117, (b30 >> 6) & 1);
                        st.z0(118, (b30 >> 5) & 1);
                        st.z0(113, (b30 >> 4) & 1);
                        st.z0(114, (b30 >> 3) & 1);
                        st.z0(115, (b30 >> 2) & 1);
                        st.z0(119, b30 & 1);
                        break;
                }
                return;
            }
            st.z0(99, bArr[i2 + 2] & 255);
            st.z0(100, bArr[i2 + 3] & 255);
            st.z0(101, bArr[i2 + 4] & 255);
            st.z0(102, bArr[i2 + 5] & 255);
            st.z0(103, bArr[i2 + 6] & 255);
            st.z0(104, bArr[i2 + 7] & 255);
            st.z0(105, bArr[i2 + 8] & 255);
            st.z0(106, bArr[i2 + 9] & 255);
            return;
        }
        byte b31 = bArr[i2 + 2];
        byte b32 = bArr[i2 + 3];
        byte b33 = bArr[i2 + 4];
        byte b34 = bArr[i2 + 6];
        byte b35 = bArr[i2 + 7];
        int i61 = i2 + 8;
        byte b36 = bArr[i61];
        int i62 = i2 + 9;
        byte b37 = bArr[i62];
        int i63 = pt.f9195c;
        if (i63 == 0 || i63 == 10 || i63 == 32 || i63 == 38) {
            st.z0(10, (b31 >> 6) & 1);
            st.z0(53, (b31 >> 5) & 1);
            st.z0(17, (b33 >> 6) & 1);
        } else if (i63 == 7) {
            st.z0(38, (b31 >> 7) & 1);
        } else if (i63 == 8 || i63 == 14 || i63 == 15) {
            st.z0(10, (b31 >> 6) & 1);
            st.z0(53, (b31 >> 5) & 1);
            st.z0(17, (b33 >> 6) & 1);
        } else if (i63 == 24) {
            st.z0(10, (b31 >> 6) & 1);
        } else if (i63 != 25) {
            switch (i63) {
                case 28:
                case 29:
                case 30:
                    st.z0(10, (b31 >> 6) & 1);
                    st.z0(53, (b31 >> 5) & 1);
                    st.z0(17, (b33 >> 6) & 1);
                    break;
                default:
                    st.z0(10, (b31 >> 6) & 1);
                    st.z0(15, (b31 >> 5) & 1);
                    st.z0(42, (b31 >> 4) & 1);
                    st.z0(62, (b31 >> 2) & 1);
                    break;
            }
        } else {
            st.z0(10, (b31 >> 6) & 1);
            st.z0(53, (b31 >> 5) & 1);
            st.z0(17, (b33 >> 6) & 1);
        }
        st.z0(13, (b31 >> 3) & 1);
        st.z0(11, (b32 >> 6) & 1);
        st.z0(12, (b32 >> 4) & 1);
        if (pt.f9195c != 24) {
            st.z0(14, (b32 >> 2) & 1);
            st.z0(30, (b33 >> 2) & 3);
            st.z0(29, b33 & 3);
        }
        st.z0(16, (b33 >> 5) & 1);
        st.z0(65, (b33 >> 4) & 1);
        if (pt.f9195c == 24) {
            st.z0(58, (b32 >> 7) & 1);
            st.z0(54, (b32 >> 0) & 1);
        }
        int i64 = b34 & DhcpPacket.DHCP_DOMAIN_NAME;
        if (i64 == 1) {
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 1;
        } else if (i64 == 3) {
            i10 = 0;
            i7 = 0;
            i9 = 0;
            i8 = 1;
        } else if (i64 == 5) {
            i10 = 0;
            i9 = 0;
            i7 = 1;
            i8 = 1;
        } else if (i64 != 6) {
            switch (i64) {
                case 11:
                    i10 = 0;
                    i7 = 0;
                    i8 = 0;
                    i9 = 1;
                    break;
                case 12:
                    i10 = 0;
                    i7 = 0;
                    i8 = 1;
                    i9 = i8;
                    break;
                case 13:
                    if (pt.f9195c != 24) {
                        i10 = 0;
                        i8 = 0;
                        i7 = 1;
                        i9 = 1;
                    } else {
                        i10 = 0;
                        i7 = 0;
                        i8 = i7;
                        i9 = i8;
                    }
                    break;
                case 14:
                    if (pt.f9195c != 24) {
                        i10 = 0;
                        i7 = 1;
                    } else {
                        i10 = 0;
                        i7 = 0;
                    }
                    i8 = i7;
                    i9 = i8;
                    break;
                default:
                    i10 = 0;
                    i7 = 0;
                    i8 = i7;
                    i9 = i8;
                    break;
            }
        } else {
            i10 = 0;
            i8 = 0;
            i9 = 0;
            i7 = 1;
        }
        st.z0(77, i64);
        st.z0(49, i10);
        st.z0(19, i7);
        st.z0(20, i8);
        st.z0(18, i9);
        st.z0(21, b35);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b36 = bArr[i62];
            b37 = bArr[i61];
        }
        byte b38 = b37;
        int i65 = b36 & 255;
        if (i65 == 254) {
            st.z0(27, -2);
        } else if (i65 != 255) {
            st.z0(27, i65 * 5);
        } else {
            st.z0(27, -3);
        }
        int i66 = b38 & 255;
        if (i66 == 254) {
            st.z0(28, -2);
        } else if (i66 != 255) {
            st.z0(28, i66 * 5);
        } else {
            st.z0(28, -3);
        }
        if (pt.a()) {
            int i67 = bArr[i2 + 13] & 255;
            int i68 = (i67 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR;
            if (i67 == 0) {
                u0.d.A3(0);
            } else {
                u0.d.A3(i68);
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f4769y);
        u0.c.f17381m.d(this.f4764t);
        y0.g.f18089d.d(this.f4768x);
        w0.e.f17810a.d(this.f4762r);
        w0.e.f17814e.d(this.f4762r);
        u0.c.f17369a.d(this.f4762r);
        u0.c.f17383o.d(this.f4766v);
        u0.c.f17385q.d(this.f4767w);
        st.r0(this.f4770z);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 174) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (st.m0(iArr, 2)) {
                z.k.s(227, 2, 61, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (st.m0(iArr, 2)) {
                z.k.s(227, 2, 62, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length < 2) {
                return;
            }
            if (iArr[0] == 170 && iArr[1] == 254) {
                z.k.s(227, 2, -3, 4, 8);
                return;
            } else {
                z.k.s(227, 2, -116, iArr[0], iArr[1]);
                return;
            }
        }
        if (i2 == 3) {
            if (iArr == null || iArr.length < 2) {
                return;
            }
            z.k.s(227, 4, 111, iArr[0], iArr[1], 0, 0);
            return;
        }
        if (i2 == 4) {
            if (iArr == null || iArr.length < 2) {
                return;
            }
            z.k.s(227, 2, PackageManager.INSTALL_PARSE_FAILED_UNEXPECTED_EXCEPTION, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1003) {
            int i3 = pt.f9195c;
            if (i3 == 6) {
                z.k.s(227, 3, -3, 2, 3, 1);
                return;
            }
            if (i3 == 30) {
                if (u0.b.f17342o == 1) {
                    z.k.s(227, 2, -3, 4, 3);
                    return;
                } else {
                    z.k.s(227, 2, -3, 4, 1);
                    return;
                }
            }
            if (iArr[0] == 1) {
                z.k.s(227, 2, -3, 1, 3);
                return;
            } else {
                z.k.s(227, 2, -3, 1, 1);
                return;
            }
        }
        if (i2 != 1005) {
            if (i2 == 1029 && T2(iArr, 2)) {
                int iW = (iArr[1] * 1024) / a.f.w();
                int i4 = (iArr[2] * CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) / a.f.i();
                z.k.s(227, 6, 44, 1, (iW >> 8) & 255, iW & 255, (i4 >> 8) & 255, i4 & 255, 0);
                return;
            }
            return;
        }
        int i5 = pt.f9195c;
        if (i5 == 6) {
            z.k.s(227, 3, -3, 2, 3, iArr[0]);
        } else if (i5 == 15 || i5 == 28) {
            z.k.s(227, 2, -3, 4, iArr[0]);
        } else {
            z.k.s(227, 2, -3, 1, 2);
        }
    }

    public void a3() {
        int[] iArr = new int[15];
        int i2 = 0;
        for (int i3 = 0; i3 < 15; i3++) {
            iArr[i3] = 32;
        }
        iArr[0] = 13;
        iArr[1] = 145;
        if (pt.f9195c == 20) {
            iArr[2] = c3();
        } else {
            iArr[2] = b3();
        }
        if (u0.b.f17315f == 1) {
            int i4 = u0.b.D;
            if (i4 == 1) {
                iArr[3] = 48;
                iArr[4] = ((w0.d.f17793j & 255) % 6) + 1 + 48;
                int i5 = w0.d.f17791h;
                if (i5 - 65536 == 0 || 1 == i5 - 65536 || 2 == i5 - 65536) {
                    int i6 = w0.d.f17792i;
                    iArr[6] = i6 / 10000 == 0 ? (i6 / 10000) + 32 : (i6 / 10000) + 48;
                    iArr[7] = ((i6 % 10000) / 1000) + 48;
                    iArr[8] = ((i6 % 1000) / 100) + 48;
                    iArr[9] = 46;
                    iArr[10] = ((i6 % 100) / 10) + 48;
                } else {
                    int i7 = w0.d.f17792i;
                    if ((i7 % 10000) / 1000 == 1) {
                        iArr[6] = ((i7 % 10000) / 1000) + 48;
                        iArr[7] = ((i7 % 1000) / 100) + 48;
                        iArr[8] = ((i7 % 100) / 10) + 48;
                        iArr[9] = (i7 % 10) + 48;
                    } else {
                        iArr[6] = 48;
                        iArr[7] = ((i7 % 1000) / 100) + 48;
                        iArr[8] = ((i7 % 100) / 10) + 48;
                        iArr[9] = (i7 % 10) + 48;
                    }
                }
            } else if (i4 == 4) {
                int i8 = o0.e.B;
                if (i8 <= 999) {
                    int i9 = i8 / 100;
                    iArr[4] = (i8 / 100) + 48;
                    int i10 = (i8 % 100) / 10;
                    iArr[5] = ((i8 % 100) / 10) + 48;
                    iArr[6] = (i8 % 10) + 48;
                } else {
                    iArr[4] = 57;
                    iArr[5] = 57;
                    iArr[6] = 57;
                }
                iArr[7] = 32;
                int i11 = o0.e.f16789r;
                iArr[8] = ((i11 / 60) / 10) + 48;
                iArr[9] = ((i11 / 60) % 10) + 48;
                iArr[10] = 58;
                iArr[11] = ((i11 % 60) / 10) + 48;
                iArr[12] = ((i11 % 60) % 10) + 48;
            } else if (i4 == 8) {
                int i12 = u0.b.u3;
                if (i12 <= 999) {
                    int i13 = i12 / 100;
                    iArr[4] = (i12 / 100) + 48;
                    int i14 = (i12 % 100) / 10;
                    iArr[5] = ((i12 % 100) / 10) + 48;
                    iArr[6] = (i12 % 10) + 48;
                } else {
                    iArr[4] = 57;
                    iArr[5] = 57;
                    iArr[6] = 57;
                }
                iArr[7] = 32;
                int i15 = u0.b.w3;
                iArr[8] = ((i15 / 60) / 10) + 48;
                iArr[9] = ((i15 / 60) % 10) + 48;
                iArr[10] = 58;
                iArr[11] = ((i15 % 60) / 10) + 48;
                iArr[12] = ((i15 % 60) % 10) + 48;
            }
        }
        int[] iArr2 = new int[16];
        iArr2[0] = 227;
        while (i2 < 15) {
            int i16 = i2 + 1;
            iArr2[i16] = (byte) iArr[i2];
            i2 = i16;
        }
        z.k.s(iArr2);
    }

    public final void i3(byte b2, String str) {
        int i2 = pt.f9195c;
        int i3 = 0;
        if (i2 != 29 && i2 != 30) {
            if (str == null) {
                str = ProxyProperties.LOCAL_EXCL_LIST;
            }
            int[] iArr = new int[35];
            byte[] bytes = str.getBytes();
            iArr[0] = 227;
            iArr[1] = 32;
            iArr[2] = b2;
            int length = bytes.length <= 32 ? bytes.length : 32;
            while (i3 < length) {
                iArr[i3 + 3] = bytes[i3];
                i3++;
            }
            z.k.s(iArr);
            return;
        }
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr2 = new int[35];
        iArr2[0] = 227;
        iArr2[1] = 32;
        iArr2[2] = b2;
        int length2 = str.length() <= 16 ? str.length() : 16;
        while (i3 < length2) {
            int iCodePointAt = str.codePointAt(i3);
            int i4 = i3 << 1;
            iArr2[i4 + 3] = (iCodePointAt >> 8) & 255;
            iArr2[i4 + 4] = iCodePointAt & 255;
            i3++;
        }
        z.k.s(iArr2);
    }

    public final void j3(int i2) {
        z.k.s(227, 2, 36, i2, 53);
    }
}
