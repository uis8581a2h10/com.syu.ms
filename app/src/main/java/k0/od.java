package k0;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.camera2.utils.CameraBinderDecorator;
import android.net.ProxyProperties;
import android.os.Process;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class od extends nt {
    public static int N = 0;
    public static int O = 0;
    public static int P = 255;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8599c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8602f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f8622z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8598b = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8600d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f8601e = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{6, 12}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 13}, new int[]{18, 13}, new int[]{19, 3}, new int[]{20, 4}, new int[]{21, 6}, new int[]{22, 2}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8603g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[][] f8604h = {new int[]{5, 8}, new int[]{6, 7}, new int[]{48, 5}, new int[]{64, 0}, new int[]{96, 29}, new int[]{112, 6}, new int[]{128, 9}, new int[]{130, 63}, new int[]{131, 25}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f8605i = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8606j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f8607k = new d();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8608l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8609m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f8610n = new e();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8611o = 5;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f8612p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f8613q = new g();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f8614r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8615s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f8616t = new h();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f8617u = new i();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f8618v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f8619w = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public o1.g0 f8620x = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f8621y = new j();
    public Runnable H = new k();
    public boolean I = true;
    public Runnable J = new b();
    public int K = -1;
    public boolean L = false;
    public String M = ProxyProperties.LOCAL_EXCL_LIST;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f8623a;

        public a(int i2) {
            this.f8623a = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            od.this.b3(this.f8623a, 0);
            od.this.I = true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            int i2 = h0.c.E;
            int i3 = 3;
            boolean z3 = true;
            boolean z4 = i2 == 5 || i2 == 3 || i2 == 4;
            switch (i2) {
                case 0:
                case 1:
                case 2:
                case 6:
                    boolean unused = od.this.L;
                    i3 = 0;
                    break;
                case 3:
                    break;
                case 4:
                    i3 = 1;
                    break;
                case 5:
                    i3 = 2;
                    break;
                default:
                    i3 = 0;
                    break;
            }
            if (od.this.K != i3) {
                od.this.K = i3;
                z2 = true;
            } else {
                z2 = false;
            }
            if (od.this.M.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                od.this.M = h0.c.f2498h;
                if (od.this.M == null) {
                    od.this.M = ProxyProperties.LOCAL_EXCL_LIST;
                    z3 = z2;
                }
            }
            if (z3) {
                if (od.this.K != 0) {
                    od odVar = od.this;
                    odVar.x3(i3, odVar.M);
                }
                if (od.this.L != z4) {
                    od.this.L = z4;
                    od.this.K = 0;
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.p();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0070  */
        /* JADX WARN: Code duplicated, block: B:28:0x009d  */
        @Override // java.lang.Runnable
        public void run() {
            od odVar = od.this;
            int i2 = odVar.f8606j + 1;
            odVar.f8606j = i2;
            if (i2 > 3) {
                odVar.f8606j = 0;
                z.k.s(227, 221, 2, od.N, od.O);
            }
            int i3 = pt.f9195c;
            if (i3 != 20) {
                if (i3 != 21) {
                    if (i3 != 93) {
                        switch (i3) {
                            case 10:
                                z.k.s(227, 238, 2, 16, 0);
                                break;
                            case 11:
                                break;
                            case 12:
                                break;
                            default:
                                switch (i3) {
                                    case 15:
                                        break;
                                    case 16:
                                        break;
                                    case 17:
                                    case 18:
                                        z.k.s(227, 238, 2, 16, 0);
                                        break;
                                    default:
                                        switch (i3) {
                                            case 25:
                                                z.k.s(227, 238, 2, 16, 0);
                                                break;
                                            case 26:
                                                break;
                                            case 27:
                                                break;
                                            default:
                                                switch (i3) {
                                                    case 31:
                                                    case 34:
                                                        z.k.s(227, 238, 2, 16, 0);
                                                        break;
                                                    case 32:
                                                        break;
                                                    case 33:
                                                        break;
                                                    default:
                                                        switch (i3) {
                                                            case 55:
                                                            case 61:
                                                            case 64:
                                                            case 67:
                                                            case 70:
                                                            case 73:
                                                            case 76:
                                                            case 79:
                                                            case 82:
                                                            case 85:
                                                            case 88:
                                                                z.k.s(227, 238, 2, 16, 0);
                                                                break;
                                                            case 56:
                                                            case 62:
                                                            case 65:
                                                            case 68:
                                                            case 71:
                                                            case 74:
                                                            case 77:
                                                            case 80:
                                                            case 83:
                                                            case 86:
                                                            case 89:
                                                                break;
                                                            case 57:
                                                            case 63:
                                                            case 66:
                                                            case 69:
                                                            case 72:
                                                            case 75:
                                                            case 78:
                                                            case 81:
                                                            case 84:
                                                            case 87:
                                                            case 90:
                                                                break;
                                                            case 58:
                                                                z.k.s(227, 238, 2, 16, 16);
                                                                break;
                                                            case 59:
                                                                z.k.s(227, 238, 2, 16, 17);
                                                                break;
                                                            case 60:
                                                                z.k.s(227, 238, 2, 16, 19);
                                                                break;
                                                            case 91:
                                                                z.k.s(227, 238, 2, 16, 18);
                                                                break;
                                                            default:
                                                                switch (i3) {
                                                                    case 95:
                                                                    case 96:
                                                                        z.k.s(227, 238, 2, 16, 0);
                                                                        break;
                                                                    case 97:
                                                                    case 98:
                                                                        break;
                                                                    case 99:
                                                                    case 100:
                                                                        break;
                                                                    default:
                                                                        switch (i3) {
                                                                            case 103:
                                                                            case 105:
                                                                            case 107:
                                                                            case 110:
                                                                            case 116:
                                                                            case 119:
                                                                            case 122:
                                                                            case 125:
                                                                            case 128:
                                                                            case 131:
                                                                                z.k.s(227, 238, 2, 16, 0);
                                                                                break;
                                                                            case 104:
                                                                            case 109:
                                                                            case 112:
                                                                            case 118:
                                                                            case 121:
                                                                            case 124:
                                                                            case 127:
                                                                                break;
                                                                            case 106:
                                                                            case 130:
                                                                            case 133:
                                                                                z.k.s(227, 238, 3, 16, 1, 2);
                                                                                break;
                                                                            case 108:
                                                                            case 111:
                                                                            case 117:
                                                                            case 120:
                                                                            case 123:
                                                                            case 126:
                                                                                break;
                                                                            case 113:
                                                                                z.k.s(227, 238, 2, 16, 32);
                                                                                break;
                                                                            case 114:
                                                                                z.k.s(227, 238, 2, 16, 33);
                                                                                break;
                                                                            case 115:
                                                                                z.k.s(227, 238, 2, 16, 34);
                                                                                break;
                                                                            case 129:
                                                                            case 132:
                                                                                break;
                                                                            default:
                                                                                switch (i3) {
                                                                                    case 135:
                                                                                    case 138:
                                                                                        z.k.s(227, 238, 2, 16, 0);
                                                                                        break;
                                                                                    case 140:
                                                                                        z.k.s(227, 238, 3, 16, 1, 2);
                                                                                        break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    }
                    z.k.s(227, 238, 3, 16, 1, 1);
                    return;
                }
                z.k.s(227, 238, 2, 16, 2);
                return;
            }
            z.k.s(227, 238, 2, 16, 1);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            od odVar = od.this;
            int i2 = odVar.f8608l;
            if (i2 > 0) {
                int i3 = i2 - 1;
                odVar.f8608l = i3;
                if (i3 == 0 && st.j0().equals("com.syu.carinfo.rzc.keleijia.KeLeiJia_Set_SeatSet")) {
                    l0.b0.l0(6, 0);
                    l0.b0.l0(6, 1);
                }
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(od.this.f8613q);
            od.this.f8611o = 5;
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            od odVar = od.this;
            int i2 = odVar.f8611o - 1;
            odVar.f8611o = i2;
            if (i2 <= 0) {
                l0.b0.p0(odVar.f8613q);
                od.this.f8611o = 5;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                switch (pt.f9191a) {
                    case 262546:
                        z.k.s(227, -30, 1, 0);
                        break;
                    case 328082:
                        z.k.s(227, -30, 1, 1);
                        break;
                    case 393618:
                        z.k.s(227, -30, 1, 4);
                        break;
                    case 459154:
                        z.k.s(227, -30, 1, 2);
                        break;
                    case 524690:
                        z.k.s(227, -30, 1, 3);
                        break;
                    case 590226:
                        z.k.s(227, -30, 1, 6);
                        break;
                }
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 200, 4, (byte) time.minute, (byte) time.hour, DateFormat.is24HourFormat(App.c()) ? (byte) 1 : (byte) 0, 0);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 144, 2, 125, 10);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = od.P;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13 && od.P == 13) {
                    z.k.s(227, 139, 1, 1);
                }
                od.P = u0.b.D;
            }
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            int i3 = u0.b.i2;
            if (i3 == 0) {
                i2 = od.this.f8622z;
            } else if (i3 == 1) {
                i2 = od.this.A;
            } else if (i3 == 2) {
                i2 = od.this.C;
            } else if (i3 == 3) {
                i2 = od.this.B;
            } else if (i3 == 5) {
                i2 = od.this.D;
            } else if (i3 == 7) {
                i2 = od.this.E;
            } else if (i3 != 8) {
                i2 = i3 != 9 ? 0 : od.this.G;
            } else {
                i2 = od.this.F;
            }
            od.this.a3(i2);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:15:0x00b3 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:16:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:26:0x00f1 A[FALL_THROUGH] */
    @Override // k0.nt
    public void S2() {
        this.f8620x.a();
        w0.e.f17810a.a(this.f8605i, 1);
        o1.y yVar = u0.c.f17369a;
        yVar.a(this.f8605i, 1);
        u0.c.f17388t.a(this.f8605i, 1);
        u0.c.f17387s.a(this.f8605i, 1);
        l0.b0.b(this.f8605i);
        u0.c.f17381m.a(this.f8612p, 1);
        l0.b0.b(this.f8607k);
        h0.d.f2525c.a(this.J, 1);
        h0.d.f2523a.a(this.J, 1);
        st.A(this.f8610n);
        int i2 = pt.f9195c;
        if (i2 == 92) {
            ot otVar = this.f8513a;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 1;
            otVar.f8829f = 1;
            otVar.f8830g = 1;
            otVar.f8838o = 1;
            otVar.f8832i = 1;
            otVar.f8841r = 1;
        } else if (i2 != 93) {
            switch (i2) {
                case 3:
                    ot otVar2 = this.f8513a;
                    otVar2.f8824a = new String[]{"com.syu.canbus"};
                    otVar2.f8828e = 1;
                    otVar2.f8829f = 1;
                    otVar2.f8830g = 1;
                    otVar2.f8838o = 0;
                    otVar2.f8832i = 0;
                    break;
                case 57:
                case 60:
                case 63:
                case 66:
                case 69:
                case 72:
                case 75:
                case 78:
                case 81:
                case 84:
                case 87:
                case 90:
                    ot otVar3 = this.f8513a;
                    otVar3.f8824a = new String[]{"com.syu.canbus"};
                    otVar3.f8828e = 1;
                    otVar3.f8829f = 1;
                    otVar3.f8830g = 1;
                    otVar3.f8838o = 1;
                    otVar3.f8832i = 1;
                    otVar3.f8841r = 1;
                    break;
                default:
                    switch (i2) {
                        case 18:
                        case 20:
                        case 21:
                            ot otVar4 = this.f8513a;
                            otVar4.f8824a = new String[]{"com.syu.canbus"};
                            otVar4.f8828e = 1;
                            otVar4.f8829f = 1;
                            otVar4.f8830g = 1;
                            otVar4.f8838o = 1;
                            otVar4.f8832i = 1;
                            break;
                        case 19:
                            yVar.a(this.f8621y, 1);
                            ot otVar5 = this.f8513a;
                            otVar5.f8824a = null;
                            otVar5.f8828e = 1;
                            otVar5.f8829f = 0;
                            otVar5.f8830g = 0;
                            otVar5.f8838o = 0;
                            otVar5.f8832i = 0;
                            break;
                        default:
                            switch (i2) {
                                default:
                                    switch (i2) {
                                        case 30:
                                        case 34:
                                            break;
                                        case 31:
                                        case 32:
                                        case 33:
                                            ot otVar6 = this.f8513a;
                                            otVar6.f8824a = new String[]{"com.syu.canbus"};
                                            otVar6.f8828e = 1;
                                            otVar6.f8829f = 1;
                                            otVar6.f8830g = 1;
                                            otVar6.f8838o = 1;
                                            otVar6.f8832i = 1;
                                            otVar6.f8841r = 1;
                                            break;
                                        case 35:
                                        case 36:
                                        case 37:
                                        case 38:
                                        case 39:
                                        case 40:
                                        case 41:
                                        case 42:
                                        case 43:
                                        case 44:
                                        case 45:
                                        case 46:
                                        case 47:
                                        case 48:
                                        case 49:
                                            ot otVar7 = this.f8513a;
                                            otVar7.f8824a = new String[]{"com.syu.canbus"};
                                            otVar7.f8828e = 1;
                                            otVar7.f8829f = 1;
                                            otVar7.f8830g = 1;
                                            otVar7.f8838o = 0;
                                            otVar7.f8832i = 0;
                                            break;
                                        default:
                                            switch (i2) {
                                                case 99:
                                                case 100:
                                                    ot otVar8 = this.f8513a;
                                                    otVar8.f8824a = new String[]{"com.syu.canbus"};
                                                    otVar8.f8828e = 1;
                                                    otVar8.f8829f = 1;
                                                    otVar8.f8830g = 1;
                                                    otVar8.f8838o = 1;
                                                    otVar8.f8832i = 1;
                                                    otVar8.f8841r = 1;
                                                    break;
                                                case 101:
                                                case 102:
                                                    ot otVar9 = this.f8513a;
                                                    otVar9.f8824a = new String[]{"com.syu.canbus"};
                                                    otVar9.f8828e = 1;
                                                    otVar9.f8829f = 1;
                                                    otVar9.f8830g = 1;
                                                    otVar9.f8838o = 0;
                                                    otVar9.f8832i = 0;
                                                    break;
                                                case 103:
                                                case 104:
                                                case 105:
                                                case 106:
                                                case 107:
                                                case 108:
                                                case 109:
                                                case 110:
                                                case 111:
                                                case 112:
                                                case 113:
                                                case 114:
                                                case 115:
                                                case 116:
                                                case 117:
                                                case 118:
                                                case 119:
                                                case 120:
                                                case 121:
                                                case 122:
                                                case 123:
                                                case 124:
                                                case 125:
                                                case 126:
                                                case 127:
                                                case 128:
                                                case 129:
                                                case 130:
                                                case 131:
                                                case 132:
                                                case 133:
                                                case 135:
                                                case 136:
                                                case 137:
                                                case 138:
                                                case 139:
                                                case 140:
                                                    break;
                                                case 134:
                                                    st.A(this.f8616t);
                                                    ot otVar10 = this.f8513a;
                                                    otVar10.f8824a = null;
                                                    otVar10.f8828e = 1;
                                                    otVar10.f8829f = 0;
                                                    otVar10.f8830g = 0;
                                                    otVar10.f8838o = 0;
                                                    otVar10.f8832i = 0;
                                                    break;
                                                default:
                                                    ot otVar11 = this.f8513a;
                                                    otVar11.f8824a = new String[]{"com.syu.canbus"};
                                                    otVar11.f8828e = 1;
                                                    otVar11.f8829f = 1;
                                                    otVar11.f8830g = 1;
                                                    otVar11.f8838o = 1;
                                                    otVar11.f8832i = 0;
                                                    otVar11.f8841r = 0;
                                                    break;
                                            }
                                            break;
                                    }
                                case 25:
                                case 26:
                                case 27:
                                    ot otVar12 = this.f8513a;
                                    otVar12.f8824a = new String[]{"com.syu.canbus"};
                                    otVar12.f8828e = 1;
                                    otVar12.f8829f = 1;
                                    otVar12.f8830g = 1;
                                    otVar12.f8838o = 1;
                                    otVar12.f8832i = 1;
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            ot otVar13 = this.f8513a;
            otVar13.f8824a = new String[]{"com.syu.canbus"};
            otVar13.f8828e = 1;
            otVar13.f8829f = 1;
            otVar13.f8830g = 1;
            otVar13.f8838o = 1;
            otVar13.f8832i = 1;
        }
        int i3 = pt.f9195c;
        if (i3 != 93 && i3 != 105 && i3 != 106) {
            switch (i3) {
                default:
                    switch (i3) {
                        case 15:
                        case 16:
                        case 17:
                            break;
                        default:
                            this.f8513a.f8840q = 0;
                            break;
                    }
                case 10:
                case 11:
                case 12:
                    this.f8513a.f8840q = 1;
                    break;
            }
        } else {
            this.f8513a.f8840q = 1;
        }
        if (i3 != 20) {
            this.f8513a.f8835l = 0;
        } else {
            this.f8513a.f8835l = 1;
        }
        if (App.c().getResources().getConfiguration().orientation == 1) {
            ot otVar14 = this.f8513a;
            otVar14.f8832i = 0;
            otVar14.f8840q = 1;
            st.z(this.f8617u);
        }
        int i4 = pt.f9191a;
        if (i4 == 262546 || i4 == 328082 || i4 == 393618 || i4 == 459154 || i4 == 524690 || i4 == 590226) {
            this.f8622z = 9;
            this.A = 10;
            this.B = 3;
            this.C = 2;
            this.D = 19;
            this.E = 25;
            this.F = 23;
            this.G = 1;
            return;
        }
        if (i4 == 655762 || i4 == 6881682 || i4 == 721298 || i4 == 6095250 || i4 == 6947218 || i4 == 786834 || i4 == 852370 || i4 == 917906 || i4 == 983442 || i4 == 1048978) {
            this.F = 1;
            this.D = 6;
            this.f8622z = 12;
            this.A = 11;
            this.B = 13;
            this.C = 14;
            this.E = 21;
            this.G = 0;
            return;
        }
        this.f8622z = 32;
        this.A = 33;
        this.B = 31;
        this.C = 30;
        this.D = 21;
        this.E = 19;
        this.F = 17;
        this.G = 9;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        int i4;
        byte b2 = bArr[i2];
        if (b2 == -127) {
            st.z0(132, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
            st.z0(133, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
            st.z0(134, (bArr[i2 + 7] & 255) | ((bArr[i2 + 8] & 1) << 16) | ((bArr[i2 + 6] & 255) << 8));
        }
        if (b2 == -126) {
            st.z0(217, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
            st.z0(218, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
            st.z0(219, ((bArr[i2 + 6] & 255) << 8) | (bArr[i2 + 7] & 255));
            int i5 = i2 + 8;
            st.z0(220, (bArr[i5] & 255) | ((bArr[i5] & 255) << 8));
            return;
        }
        if (b2 == 61) {
            int i6 = i2 + 2;
            if ((bArr[i6] & 128) == 0) {
                switch (bArr[i6] & 127) {
                    case 0:
                        l0.b0.l0(15, 0);
                        l0.b0.l0(15, 1);
                        break;
                    case 1:
                        l0.b0.l0(6, 0);
                        l0.b0.l0(6, 1);
                        break;
                    case 2:
                        l0.b0.l0(10, 0);
                        l0.b0.l0(10, 1);
                        break;
                    case 3:
                        l0.b0.l0(58, 0);
                        l0.b0.l0(58, 1);
                        break;
                    case 4:
                        l0.b0.l0(9, 0);
                        l0.b0.l0(9, 1);
                        break;
                    case 5:
                        l0.b0.l0(25, 0);
                        l0.b0.l0(25, 1);
                        break;
                    case 6:
                        l0.b0.l0(65, 0);
                        l0.b0.l0(65, 1);
                        break;
                    case 7:
                        l0.b0.l0(5, 0);
                        l0.b0.l0(5, 1);
                        break;
                    case 8:
                        l0.b0.l0(1, 0);
                        l0.b0.l0(1, 1);
                        break;
                }
            }
            if ((bArr[i6] & 128) != 0) {
                switch (bArr[i6] & 127) {
                    case 0:
                        l0.b0.l0(15, 0);
                        l0.b0.l0(15, 1);
                        break;
                    case 1:
                        l0.b0.l0(6, 0);
                        l0.b0.l0(6, 1);
                        break;
                    case 2:
                        l0.b0.l0(10, 0);
                        l0.b0.l0(10, 1);
                        break;
                    case 3:
                        l0.b0.l0(1, 0);
                        l0.b0.l0(1, 1);
                        break;
                    case 4:
                        l0.b0.l0(55, 0);
                        l0.b0.l0(55, 1);
                        break;
                    case 5:
                        l0.b0.l0(25, 0);
                        l0.b0.l0(25, 1);
                        break;
                    case 6:
                        l0.b0.l0(12, 0);
                        l0.b0.l0(12, 1);
                        break;
                    case 7:
                        l0.b0.l0(5, 0);
                        l0.b0.l0(5, 1);
                        break;
                    case 8:
                        l0.b0.l0(1, 0);
                        l0.b0.l0(1, 1);
                        break;
                }
            }
            return;
        }
        if (b2 == 62) {
            int i7 = bArr[i2 + 2] & 255;
            if (i7 == 0) {
                int i8 = i2 + 3;
                int i9 = bArr[i8] & 3;
                if (i9 == 1) {
                    for (int i10 = 0; i10 < ((bArr[i8] >> 2) & 63); i10++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                    return;
                }
                if (i9 != 2) {
                    return;
                }
                for (int i11 = 0; i11 < ((bArr[i8] >> 2) & 63); i11++) {
                    l0.b0.l0(31, 0);
                }
                l0.b0.l0(31, 1);
                return;
            }
            if (i7 == 1) {
                l0.b0.l0(12, 0);
                l0.b0.l0(12, 1);
                return;
            }
            if (i7 == 2) {
                l0.b0.l0(25, 0);
                l0.b0.l0(25, 1);
                return;
            }
            if (i7 == 16) {
                l0.b0.l0(34, 0);
                l0.b0.l0(34, 1);
                return;
            }
            if (i7 == 20) {
                l0.b0.l0(34, 0);
                l0.b0.l0(34, 1);
                return;
            }
            if (i7 == 32) {
                l0.b0.l0(35, 0);
                l0.b0.l0(35, 1);
                return;
            }
            if (i7 == 36) {
                l0.b0.l0(35, 0);
                l0.b0.l0(35, 1);
                return;
            }
            if (i7 == 48) {
                l0.b0.l0(32, 0);
                l0.b0.l0(32, 1);
                return;
            }
            if (i7 == 52) {
                l0.b0.l0(32, 0);
                l0.b0.l0(32, 1);
                return;
            } else if (i7 == 64) {
                l0.b0.l0(33, 0);
                l0.b0.l0(33, 1);
                return;
            } else {
                if (i7 != 68) {
                    return;
                }
                l0.b0.l0(33, 0);
                l0.b0.l0(33, 1);
                return;
            }
        }
        if (b2 == 64) {
            st.z0(188, bArr[i2 + 2] & 256);
            return;
        }
        if (b2 == 65) {
            byte b3 = bArr[i2 + 2];
            if (b3 == 1) {
                st.z0(137, bArr[i2 + 5] & 1);
            }
            if (b3 == 2) {
                int i12 = ((((bArr[i2 + 14] << 8) & 65280) | (bArr[i2 + 15] & 255)) & 65535) / 100;
                st.z0(98, i12);
                st.z0(1031, i12);
            }
            if (b3 == 3) {
                int i13 = ((bArr[i2 + 4] & 255) | ((bArr[i2 + 3] << 8) & 65280)) & 65535;
                st.z0(99, i13);
                st.z0(1032, i13);
                return;
            }
            return;
        }
        switch (b2) {
            case -113:
                if (bArr[i2 + 2] == 1) {
                    int i14 = u0.b.D;
                    if (i14 != 12) {
                        this.f8598b = i14;
                        u0.b.f17306c.c(12);
                    }
                } else if (u0.b.D == 12) {
                    u0.b.f17306c.c(this.f8598b);
                }
                break;
            case PackageManager.INSTALL_FAILED_USER_RESTRICTED /* -111 */:
                int i15 = i2 + 2;
                int i16 = bArr[i15] & 255;
                int i17 = this.f8615s;
                if (i17 != i16) {
                    if (i16 != 0) {
                        if (y0.f.f18050i != 1) {
                            l0.b0.l0(12, 0);
                            l0.b0.l0(12, 1);
                        }
                    } else if (i17 == 1 && i16 == 0 && y0.f.f18050i == 1) {
                        l0.b0.l0(12, 0);
                        l0.b0.l0(12, 1);
                    }
                    st.z0(180, bArr[i15] & 255);
                    this.f8615s = i16;
                }
                break;
            case PackageManager.INSTALL_PARSE_FAILED_MANIFEST_EMPTY /* -109 */:
                st.z0(191, bArr[i2 + 2] & 255);
                st.z0(192, bArr[i2 + 3] & 255);
                st.z0(193, bArr[i2 + 4] & 255);
                st.z0(194, bArr[i2 + 5] & 255);
                st.z0(195, bArr[i2 + 6] & 255);
                st.z0(221, bArr[i2 + 7] & 255);
                break;
            case -96:
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                this.f8603g = b4 & 255;
                int i18 = 0;
                while (true) {
                    iArr = this.f8604h;
                    if (i18 < iArr.length) {
                        int i19 = this.f8603g;
                        if (i19 != iArr[i18][0]) {
                            i18++;
                        } else if (i19 != 0) {
                            this.f8602f = i18;
                        }
                    }
                }
                if ((b5 & 255) == 1) {
                    l0.b0.l0(iArr[this.f8602f][1], 0);
                    l0.b0.l0(this.f8604h[this.f8602f][1], 1);
                }
                break;
            case 10:
                st.z0(157, bArr[i2 + 2] & 255);
                break;
            case 16:
                st.z0(158, bArr[i2 + 2] & 255);
                break;
            case 40:
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    int i20 = i2 + 2;
                    st.z0(1, (bArr[i20] >> 7) & 1);
                    st.z0(2, (bArr[i20] >> 6) & 1);
                } else {
                    int i21 = i2 + 2;
                    st.z0(2, (bArr[i21] >> 7) & 1);
                    st.z0(1, (bArr[i21] >> 6) & 1);
                }
                int i22 = i2 + 2;
                st.z0(4, (bArr[i22] >> 5) & 1);
                st.z0(3, (bArr[i22] >> 4) & 1);
                st.z0(5, (bArr[i22] >> 3) & 1);
                st.z0(0, (bArr[i22] >> 2) & 1);
                if (pt.a()) {
                    int i23 = bArr[i2 + 3] & 255;
                    if (i23 == 254 || i23 == 255) {
                        u0.d.A3(0);
                    } else if (i23 <= 160) {
                        u0.d.A3((i23 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                    }
                }
                break;
            case 48:
                if (pt.a()) {
                    byte b6 = bArr[i2 + 2];
                    byte b7 = bArr[i2 + 3];
                    if (!this.f8614r) {
                        st.l(b7, b6, false, 5400);
                    }
                }
                break;
            case 82:
                switch (bArr[i2 + 2] & 255) {
                    case 48:
                        st.z0(31, bArr[i2 + 3] & 255);
                        break;
                    case 49:
                        st.z0(29, bArr[i2 + 3] & 255);
                        break;
                    case 50:
                        st.z0(32, bArr[i2 + 3] & 255);
                        break;
                    case 51:
                        st.z0(30, bArr[i2 + 3] & 255);
                        break;
                    case 52:
                        st.z0(52, bArr[i2 + 3] & 255);
                        break;
                }
                break;
            case 97:
                st.z0(143, bArr[i2 + 2] & 255);
                st.z0(139, bArr[i2 + 3] & 255);
                st.z0(140, bArr[i2 + 4] & 255);
                st.z0(141, bArr[i2 + 5] & 255);
                st.z0(142, bArr[i2 + 6] & 255);
                break;
            case 125:
                int i24 = bArr[i2 + 2] & 255;
                if (i24 == 1) {
                    if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                        int i25 = i2 + 3;
                        l0.c0.b((bArr[i25] >> 3) & 1, (bArr[i25] >> 4) & 1, 0);
                    } else {
                        int i26 = i2 + 3;
                        l0.c0.a((bArr[i26] >> 3) & 1, (bArr[i26] >> 4) & 1, 0);
                    }
                    break;
                } else if (i24 == 3) {
                    int i27 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                    st.z0(1031, i27);
                    o1.x.C(pt.f9201f, 1049, new int[]{1, i27}, null, null);
                    break;
                } else if (i24 == 8) {
                    st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                    this.f8614r = true;
                    break;
                } else if (i24 == 10) {
                    st.z0(1032, ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 4);
                    break;
                }
                break;
            case 127:
                st.M(new String(bArr, i2 + 2, i3 - 2));
                break;
            default:
                switch (b2) {
                    case 32:
                        int i28 = i2 + 2;
                        if ((bArr[i28] & 255) == 143) {
                            int i29 = u0.b.D;
                            if (i29 != 12) {
                                if (i29 != 12) {
                                    u0.b.f17306c.c(12);
                                }
                            } else if (i29 == 12) {
                                u0.b.f17306c.c(this.f8598b);
                            }
                        } else if (pt.a()) {
                            byte b8 = bArr[i28];
                            byte b9 = bArr[i2 + 3];
                            this.f8600d = b8 & 255;
                            int i30 = 0;
                            while (true) {
                                iArr2 = this.f8601e;
                                if (i30 < iArr2.length) {
                                    int i31 = this.f8600d;
                                    if (i31 != iArr2[i30][0]) {
                                        i30++;
                                    } else if (i31 != 0) {
                                        this.f8599c = i30;
                                    }
                                }
                            }
                            int i32 = this.f8600d;
                            if (i32 != 6) {
                                if (i32 == 9 || i32 == 10) {
                                    if ((b9 & 255) == 1) {
                                        int i33 = h0.c.E;
                                        if (i33 == 3 || i33 == 5) {
                                            l0.b0.l0(26, 0);
                                            l0.b0.l0(26, 1);
                                        } else {
                                            l0.b0.l0(18, 0);
                                            l0.b0.l0(18, 1);
                                        }
                                    }
                                } else if (i32 != 19) {
                                    if (i32 != 20) {
                                        int i34 = b9 & 255;
                                        if (i34 == 1) {
                                            if (i30 < iArr2.length) {
                                                l0.b0.l0(iArr2[i30][1], 0);
                                            }
                                        } else if (i34 == 0) {
                                            int i35 = this.f8599c;
                                            if (i35 < iArr2.length) {
                                                i4 = 255;
                                                if (i35 != 255) {
                                                    l0.b0.l0(iArr2[i35][1], 1);
                                                }
                                            } else {
                                                i4 = 255;
                                            }
                                            this.f8599c = i4;
                                        }
                                    } else if ((b9 & 255) == 1) {
                                        if (pt.f9195c == 94) {
                                            int i36 = h0.c.E;
                                            if (i36 == 3 || i36 == 4 || i36 == 5) {
                                                l0.b0.l0(26, 0);
                                                l0.b0.l0(26, 1);
                                            } else {
                                                l0.b0.l0(4, 0);
                                                l0.b0.l0(4, 1);
                                            }
                                        } else {
                                            l0.b0.l0(4, 0);
                                            l0.b0.l0(4, 1);
                                        }
                                    }
                                } else if ((b9 & 255) == 1) {
                                    if (pt.f9195c != 94) {
                                        l0.b0.l0(3, 0);
                                        l0.b0.l0(3, 1);
                                    } else if (h0.c.E != 4) {
                                        l0.b0.l0(3, 0);
                                        l0.b0.l0(3, 1);
                                    } else {
                                        l0.b0.l0(18, 0);
                                        l0.b0.l0(18, 1);
                                    }
                                }
                            } else if (pt.f9195c == 94) {
                                int i37 = b9 & 255;
                                if (i37 == 1) {
                                    l0.b0.l0(0, 0);
                                } else if (i37 == 0) {
                                    l0.b0.l0(0, 1);
                                }
                            } else if ((b9 & 255) == 1) {
                                l0.b0.l0(12, 0);
                                l0.b0.l0(12, 1);
                            }
                        }
                        break;
                    case 33:
                        int i38 = pt.f9191a;
                        if (i38 == 65938 || i38 == 131474) {
                            byte b10 = bArr[i2 + 2];
                            byte b11 = bArr[i2 + 3];
                            byte b12 = bArr[i2 + 4];
                            byte b13 = bArr[i2 + 5];
                            byte b14 = bArr[i2 + 6];
                            byte b15 = bArr[i2 + 7];
                            st.z0(204, b11);
                            st.z0(11, (b10 >> 6) & 1);
                            st.z0(12, (b10 >> 4) & 3);
                            st.z0(13, (b10 >> 3) & 1);
                            st.z0(14, (b10 >> 2) & 1);
                            st.z0(16, (b10 >> 1) & 1);
                            st.z0(65, (b10 >> 0) & 1);
                            st.z0(20, (b11 >> 2) & 1);
                            st.z0(19, (b11 >> 1) & 1);
                            st.z0(18, (b11 >> 0) & 1);
                            st.z0(21, b12 & 255);
                            if (b13 == 0) {
                                st.z0(27, -1);
                            } else if (b13 == 254) {
                                st.z0(27, -2);
                            } else if (b13 != 255) {
                                st.z0(27, b13);
                            } else {
                                st.z0(27, -3);
                            }
                            if (b14 == 0) {
                                st.z0(28, -1);
                            } else if (b14 == 254) {
                                st.z0(28, -2);
                            } else if (b14 != 255) {
                                st.z0(28, b14);
                            } else {
                                st.z0(28, -3);
                            }
                            st.z0(54, (b15 >> 5) & 1);
                            st.z0(56, (b15 >> 6) & 3);
                        } else {
                            int i39 = bArr[i2 + 2] & 255;
                            int i40 = bArr[i2 + 3] & 255;
                            int i41 = bArr[i2 + 4] & 255;
                            int i42 = bArr[i2 + 5] & 255;
                            int i43 = bArr[i2 + 6] & 255;
                            st.z0(54, (i39 >> 7) & 1);
                            if (pt.f9191a != 8782226) {
                                st.z0(11, (i39 >> 6) & 1);
                            } else if (((i39 >> 6) & 1) == 1) {
                                st.z0(11, 0);
                            } else {
                                st.z0(11, 1);
                            }
                            st.z0(12, 3 & (i39 >> 4));
                            st.z0(13, (i39 >> 3) & 1);
                            st.z0(14, (i39 >> 2) & 1);
                            st.z0(16, (i39 >> 1) & 1);
                            st.z0(65, (i39 >> 0) & 1);
                            st.z0(52, (i40 >> 7) & 1);
                            st.z0(71, (i40 >> 6) & 1);
                            st.z0(70, (i40 >> 5) & 1);
                            st.z0(80, (i40 >> 4) & 1);
                            st.z0(20, (i40 >> 2) & 1);
                            st.z0(19, (i40 >> 1) & 1);
                            st.z0(18, (i40 >> 0) & 1);
                            st.z0(21, i41 & 255);
                            if (i42 == 0) {
                                st.z0(27, -1);
                            } else if (i42 == 254) {
                                st.z0(27, -2);
                            } else if (i42 != 255) {
                                st.z0(27, i42);
                            } else {
                                st.z0(27, -3);
                            }
                            if (i43 == 0) {
                                st.z0(28, -1);
                            } else if (i43 == 254) {
                                st.z0(28, -2);
                            } else if (i43 != 255) {
                                st.z0(28, i43);
                            } else {
                                st.z0(28, -3);
                            }
                            st.z0(204, i40);
                        }
                        break;
                    case 34:
                        if (pt.a()) {
                            u0.d.R2(l0.c0.Z0(bArr[i2 + 2] & 255));
                            u0.d.S2(l0.c0.Z0(bArr[i2 + 3] & 255));
                            u0.d.T2(l0.c0.Z0(bArr[i2 + 4] & 255));
                            u0.d.U2(l0.c0.Z0(bArr[i2 + 5] & 255));
                        }
                        break;
                    case 35:
                        if (pt.a()) {
                            int i44 = i2 + 2;
                            int i45 = bArr[i44] & 255;
                            int i46 = i2 + 3;
                            int i47 = bArr[i46] & 255;
                            int i48 = i2 + 4;
                            int i49 = bArr[i48] & 255;
                            int i50 = i2 + 5;
                            int i51 = bArr[i50] & 255;
                            if (i45 == 0 && i47 == 0 && i49 == 0 && i51 == 0) {
                                u0.d.C2(0);
                            } else if ((l0.c0.f13057g != i45 || l0.c0.f13058h != i47 || l0.c0.f13059i != i49 || l0.c0.f13060j != i51) && u0.b.f17342o == 0) {
                                u0.d.C2(1);
                                l0.c0.f13061k = 4;
                                l0.b0.b(l0.c0.f13062l);
                            }
                            l0.c0.f13057g = i45;
                            l0.c0.f13058h = i47;
                            l0.c0.f13059i = i49;
                            l0.c0.f13060j = i51;
                            u0.d.D2(l0.c0.Z0(bArr[i44] & 255));
                            u0.d.E2(l0.c0.Z0(bArr[i46] & 255));
                            u0.d.F2(l0.c0.Z0(bArr[i48] & 255));
                            u0.d.G2(l0.c0.Z0(bArr[i50] & 255));
                        }
                        break;
                    case 36:
                        u0.d.I2(l0.c0.Z0(bArr[i2 + 2] & 255));
                        u0.d.K2(l0.c0.Z0(bArr[i2 + 3] & 255));
                        u0.d.J2(l0.c0.Z0(bArr[i2 + 4] & 255));
                        u0.d.H2(l0.c0.Z0(bArr[i2 + 5] & 255));
                        break;
                    case 37:
                        u0.d.O2(l0.c0.Z0(bArr[i2 + 2] & 255));
                        u0.d.Q2(l0.c0.Z0(bArr[i2 + 3] & 255));
                        u0.d.P2(l0.c0.Z0(bArr[i2 + 4] & 255));
                        u0.d.N2(l0.c0.Z0(bArr[i2 + 5] & 255));
                        break;
                    default:
                        switch (b2) {
                            case 113:
                                byte b16 = bArr[i2 + 2];
                                byte b17 = bArr[i2 + 3];
                                byte b18 = bArr[i2 + 4];
                                byte b19 = bArr[i2 + 5];
                                byte b20 = bArr[i2 + 6];
                                byte b21 = bArr[i2 + 7];
                                byte b22 = bArr[i2 + 8];
                                st.z0(144, (b16 >> 7) & 1);
                                st.z0(145, (b16 >> 6) & 1);
                                st.z0(100, (b16 >> 4) & 3);
                                st.z0(101, (b16 >> 3) & 1);
                                st.z0(102, (b16 >> 2) & 1);
                                st.z0(103, (b16 >> 1) & 1);
                                st.z0(104, (b16 >> 0) & 1);
                                st.z0(159, (b17 >> 5) & 7);
                                st.z0(163, (b17 >> 4) & 1);
                                st.z0(105, (b17 >> 3) & 1);
                                st.z0(106, (b17 >> 2) & 1);
                                st.z0(107, (b17 >> 0) & 3);
                                st.z0(108, (b18 >> 7) & 1);
                                st.z0(109, (b18 >> 6) & 1);
                                st.z0(110, (b18 >> 5) & 1);
                                st.z0(111, (b18 >> 4) & 1);
                                int i52 = (b18 >> 3) & 1;
                                st.z0(112, i52);
                                st.z0(162, i52);
                                st.z0(113, (b18 >> 2) & 1);
                                st.z0(114, (b18 >> 0) & 3);
                                st.z0(161, b19 & 255);
                                st.z0(135, b20 & 255);
                                st.z0(115, b21 & 255);
                                st.z0(116, b22 & 255);
                                int i53 = pt.f9191a;
                                if (65938 == i53 || 131474 == i53 || 590226 == i53) {
                                    byte b23 = bArr[i2 + 9];
                                    byte b24 = bArr[i2 + 10];
                                    byte b25 = bArr[i2 + 11];
                                    byte b26 = bArr[i2 + 12];
                                    byte b27 = bArr[i2 + 13];
                                    byte b28 = bArr[i2 + 14];
                                    st.z0(117, (b23 >> 7) & 1);
                                    st.z0(118, (b23 >> 6) & 1);
                                    st.z0(119, (b24 >> 7) & 1);
                                    st.z0(120, (b24 >> 6) & 1);
                                    st.z0(121, (b24 >> 5) & 1);
                                    st.z0(122, b24 & 7);
                                    st.z0(123, b25);
                                    st.z0(124, (b26 >> 7) & 1);
                                    st.z0(125, 3 & (b26 >> 5));
                                    st.z0(126, 15 & b26);
                                    st.z0(127, (b27 >> 7) & 1);
                                    st.z0(128, (b27 >> 6) & 1);
                                    st.z0(129, (b27 >> 5) & 1);
                                    st.z0(130, (b27 >> 4) & 1);
                                    st.z0(131, b28 & 1);
                                } else if (65938 == i53 || 1048978 == i53 || 1376658 == i53 || 1769874 == i53) {
                                    byte b29 = bArr[i2 + 9];
                                    byte b30 = bArr[i2 + 10];
                                    byte b31 = bArr[i2 + 11];
                                    st.z0(160, (b29 >> 7) & 1);
                                    st.z0(146, (b29 >> 6) & 1);
                                    st.z0(147, (b29 >> 5) & 1);
                                    st.z0(148, (b29 >> 4) & 1);
                                    st.z0(149, (b29 >> 3) & 1);
                                    st.z0(150, (b29 >> 0) & 7);
                                    st.z0(151, (b30 >> 0) & 255);
                                    st.z0(152, (b31 >> 7) & 1);
                                    st.z0(153, (b31 >> 4) & 7);
                                    st.z0(154, 3 & (b31 >> 2));
                                    st.z0(155, (b31 >> 1) & 1);
                                    st.z0(156, (b31 >> 0) & 1);
                                } else {
                                    byte b32 = bArr[i2 + 9];
                                    byte b33 = bArr[i2 + 10];
                                    byte b34 = bArr[i2 + 11];
                                    st.z0(160, (b32 >> 7) & 1);
                                    st.z0(146, (b32 >> 6) & 1);
                                    st.z0(147, (b32 >> 5) & 1);
                                    st.z0(148, (b32 >> 4) & 1);
                                    st.z0(149, (b32 >> 3) & 1);
                                    st.z0(150, (b32 >> 0) & 7);
                                    st.z0(151, (b33 >> 0) & 255);
                                    st.z0(152, (b34 >> 7) & 1);
                                    st.z0(153, (b34 >> 4) & 7);
                                    st.z0(154, 3 & (b34 >> 2));
                                    st.z0(155, (b34 >> 1) & 1);
                                    st.z0(156, (b34 >> 0) & 1);
                                }
                                break;
                            case 114:
                                switch (bArr[i2 + 2]) {
                                    case -112:
                                        st.z0(164, bArr[i2 + 3] & 255);
                                        break;
                                    case PackageManager.INSTALL_FAILED_USER_RESTRICTED /* -111 */:
                                        st.z0(165, bArr[i2 + 3] & 255);
                                        break;
                                    case -110:
                                        st.z0(166, bArr[i2 + 3] & 255);
                                        break;
                                    case PackageManager.INSTALL_PARSE_FAILED_MANIFEST_EMPTY /* -109 */:
                                        st.z0(167, bArr[i2 + 3] & 255);
                                        break;
                                    case PackageManager.INSTALL_PARSE_FAILED_MANIFEST_MALFORMED /* -108 */:
                                        st.z0(196, bArr[i2 + 3] & 255);
                                        break;
                                    case PackageManager.INSTALL_PARSE_FAILED_BAD_SHARED_USER_ID /* -107 */:
                                        st.z0(197, bArr[i2 + 3] & 255);
                                        break;
                                    case PackageManager.INSTALL_PARSE_FAILED_BAD_PACKAGE_NAME /* -106 */:
                                        st.z0(198, bArr[i2 + 3] & 255);
                                        break;
                                    case PackageManager.INSTALL_PARSE_FAILED_CERTIFICATE_ENCODING /* -105 */:
                                        st.z0(199, bArr[i2 + 3] & 255);
                                        break;
                                    case PackageManager.INSTALL_PARSE_FAILED_INCONSISTENT_CERTIFICATES /* -104 */:
                                        st.z0(200, bArr[i2 + 3] & 255);
                                        break;
                                    case PackageManager.INSTALL_PARSE_FAILED_NO_CERTIFICATES /* -103 */:
                                        st.z0(201, bArr[i2 + 3] & 255);
                                        break;
                                    case PackageManager.INSTALL_PARSE_FAILED_UNEXPECTED_EXCEPTION /* -102 */:
                                        st.z0(202, bArr[i2 + 3] & 255);
                                        break;
                                    case PackageManager.INSTALL_PARSE_FAILED_BAD_MANIFEST /* -101 */:
                                        st.z0(203, bArr[i2 + 3] & 255);
                                        break;
                                    case -96:
                                        st.z0(168, bArr[i2 + 3] & 255);
                                        break;
                                    case CameraBinderDecorator.EOPNOTSUPP /* -95 */:
                                        st.z0(169, bArr[i2 + 3] & 255);
                                        break;
                                    case -94:
                                        st.z0(170, bArr[i2 + 3] & 255);
                                        break;
                                    case -93:
                                        st.z0(171, bArr[i2 + 3] & 255);
                                        break;
                                    case -92:
                                        st.z0(172, bArr[i2 + 3] & 255);
                                        break;
                                }
                                break;
                            case 115:
                                int i54 = i2 + 2;
                                st.z0(183, (bArr[i54] >> 7) & 1);
                                st.z0(173, (bArr[i54] >> 6) & 1);
                                st.z0(174, (bArr[i54] >> 5) & 1);
                                st.z0(175, (bArr[i54] >> 4) & 1);
                                st.z0(176, (bArr[i54] >> 3) & 1);
                                st.z0(177, (bArr[i54] >> 2) & 1);
                                st.z0(178, (bArr[i54] >> 1) & 1);
                                st.z0(179, (bArr[i54] >> 0) & 1);
                                int i55 = i2 + 3;
                                st.z0(215, (bArr[i55] >> 7) & 1);
                                st.z0(216, (bArr[i55] >> 6) & 1);
                                st.z0(184, (bArr[i55] >> 3) & 1);
                                st.z0(181, (bArr[i55] >> 2) & 1);
                                st.z0(182, (bArr[i55] >> 0) & 3);
                                int i56 = i2 + 4;
                                st.z0(185, (bArr[i56] >> 3) & 1);
                                st.z0(186, (bArr[i56] >> 2) & 1);
                                st.z0(187, (bArr[i56] >> 0) & 3);
                                st.z0(205, (bArr[i56] >> 7) & 1);
                                st.z0(206, (bArr[i56] >> 6) & 1);
                                st.z0(207, (bArr[i56] >> 4) & 3);
                                int i57 = i2 + 7;
                                st.z0(208, (bArr[i57] >> 7) & 1);
                                st.z0(209, (bArr[i57] >> 6) & 1);
                                st.z0(210, (bArr[i57] >> 5) & 1);
                                st.z0(211, (bArr[i57] >> 4) & 1);
                                st.z0(212, (bArr[i57] >> 3) & 1);
                                st.z0(213, (bArr[i57] >> 2) & 1);
                                st.z0(214, (bArr[i57] >> 0) & 3);
                                int i58 = (bArr[i2 + 5] == 0 && bArr[i2 + 6] == 0) ? 0 : 1;
                                if (this.f8609m != i58) {
                                    this.f8609m = i58;
                                    if (i58 == 1) {
                                        v3();
                                    } else {
                                        this.f8608l = 3;
                                    }
                                }
                                break;
                            case 116:
                                int i59 = i2 + 2;
                                if (bArr[i59] != 0) {
                                    st.a(1);
                                } else {
                                    st.a(0);
                                }
                                byte b35 = bArr[i59];
                                if (b35 == 1) {
                                    st.z0(Process.MEDIA_UID, 0);
                                    break;
                                } else if (b35 == 2) {
                                    st.z0(Process.MEDIA_UID, 1);
                                    break;
                                } else if (b35 == 3) {
                                    st.z0(Process.MEDIA_UID, 3);
                                    break;
                                } else if (b35 == 4) {
                                    st.z0(Process.MEDIA_UID, 2);
                                    break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f8620x.j();
        st.r0(this.f8610n);
        l0.b0.p0(this.f8605i);
        w0.e.f17810a.d(this.f8605i);
        o1.y yVar = u0.c.f17369a;
        yVar.d(this.f8605i);
        u0.c.f17388t.d(this.f8605i);
        u0.c.f17387s.d(this.f8605i);
        h0.d.f2525c.d(this.J);
        h0.d.f2523a.d(this.J);
        l0.b0.p0(this.f8607k);
        yVar.d(this.f8621y);
        l0.b0.p0(this.f8613q);
        u0.c.f17381m.d(this.f8612p);
        l0.b0.p0(this.f8613q);
        st.q0(this.f8617u);
        st.r0(this.f8616t);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 222) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            b3(iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            if (T2(iArr, 2)) {
                z.k.s(227, 131, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 2) {
            w3(iArr[0], iArr[1]);
            return;
        }
        if (i2 == 3) {
            if (T2(iArr, 2)) {
                z.k.s(227, 144, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 4) {
            if (T2(iArr, 2)) {
                z.k.s(227, 169, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 5) {
            if (T2(iArr, 2)) {
                z.k.s(227, 169, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                return;
            }
            return;
        }
        if (i2 != 1005) {
            return;
        }
        a.f.p().t(LogType.CANBUS, "FinalCanbus.C_CAMERA_MODE ==  " + iArr[0]);
        if (iArr.length > 0) {
            int i3 = iArr[0];
            if (i3 == 1) {
                z.k.s(227, 131, 2, 176, 2);
                return;
            }
            if (i3 == 2) {
                z.k.s(227, 131, 2, 176, 4);
            } else if (i3 != 3) {
                z.k.s(227, 131, 2, 176, 1);
            } else {
                z.k.s(227, 131, 2, 176, 3);
            }
        }
    }

    public final void a3(int i2) {
        if (this.I) {
            this.I = false;
            b3(i2, 1);
            o1.l.a().postDelayed(new a(i2), 100L);
        }
    }

    public void b3(int i2, int i3) {
        int i4 = pt.f9191a;
        if (i4 == 262546 || i4 == 328082 || i4 == 393618 || i4 == 459154 || i4 == 524690 || i4 == 590226) {
            z.k.s(227, 224, 2, i2, i3);
        } else if (i4 == 65938 || i4 == 131474) {
            z.k.s(227, 149, 2, i2, i3);
        } else {
            z.k.s(227, 168, 2, i2, i3);
        }
    }

    public final void v3() {
        try {
            if (st.j0().equals("com.syu.carinfo.rzc.keleijia.KeLeiJia_Set_SeatSet")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.keleijia.KeLeiJia_Set_SeatSet");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void w3(int i2, int i3) {
        st.z0(189, i2);
        z.k.s(227, -35, 2, i2, i3);
        N = i2;
        int iB = this.f8620x.b(1, 0);
        int i4 = N;
        if (iB != i4) {
            this.f8620x.g(1, i4);
        }
        st.z0(190, i3);
        O = i3;
        int iB2 = this.f8620x.b(2, 0);
        int i5 = O;
        if (iB2 != i5) {
            this.f8620x.g(2, i5);
        }
    }

    public final void x3(int i2, String str) {
        if (str == null) {
            return;
        }
        int length = str.length() <= 15 ? str.length() : 15;
        byte[] bArr = new byte[20];
        char[] charArray = str.toCharArray();
        for (int i3 = 0; i3 < length; i3++) {
            bArr[i3] = (byte) charArray[i3];
        }
        int[] iArr = new int[(length + 10) - 4];
        iArr[0] = -29;
        iArr[1] = -64;
        iArr[2] = ((byte) length) + 3;
        iArr[3] = 5;
        iArr[4] = (byte) i2;
        iArr[5] = 1;
        for (int i4 = 0; i4 < length; i4++) {
            iArr[6 + i4] = bArr[i4];
        }
        z.k.s(iArr);
    }
}
