package k0;

import android.content.Intent;
import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.os.Environment;
import android.os.Process;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import com.syu.jni.ToolsJni;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class wj extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11754e = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11755f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11756g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[][] f11757h = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{8, 3}, new int[]{9, 4}, new int[]{12, 2}, new int[]{23, 1}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[][] f11758i = {new int[]{1, 0}, new int[]{16, 29}, new int[]{43, 5}, new int[]{44, 2}, new int[]{47, 9}, new int[]{57, 25}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11759j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11760k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11761l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11762m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11763n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11764o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11765p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f11766q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f11767r = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11768s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f11769t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11770u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f11771v = new d();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f11772w = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f11773x = Environment.getExternalStorageDirectory() + "/.vin";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f11774y = new e();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f11775z = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.i2;
            if (i2 == 0) {
                wj.this.a3(12);
                return;
            }
            if (i2 == 1) {
                wj.this.a3(11);
                return;
            }
            if (i2 != 9) {
                return;
            }
            if (st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheUINissanAirControlAct")) {
                if (pt.f9203g[10] == 1) {
                    l0.b0.l0(62, 0);
                    l0.b0.l0(62, 1);
                }
            } else if (pt.f9203g[10] == 0) {
                l0.b0.l0(62, 0);
                l0.b0.l0(62, 1);
            }
            wj.this.a3(1);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f.p().t(LogType.CANBUS, "DataMain.sBspAirKey ---> " + u0.b.E0);
            switch (u0.b.E0) {
                case i.a.Theme_actionModePopupWindowStyle /* 244 */:
                    wj.this.a3(12);
                    break;
                case i.a.Theme_preferenceFragmentStyle /* 245 */:
                    wj.this.a3(5);
                    break;
                case i.a.Theme_preferencePanelStyle /* 246 */:
                    wj.this.a3(14);
                    break;
                case i.a.Theme_preferenceHeaderPanelStyle /* 247 */:
                    wj.this.a3(13);
                    break;
                case 248:
                    wj.this.a3(7);
                    break;
                case 249:
                    wj.this.a3(21);
                    break;
                case 250:
                    wj.this.a3(2);
                    break;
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
            byte b2 = DateFormat.is24HourFormat(App.c()) ? (byte) 1 : (byte) 0;
            byte b3 = (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN);
            byte b4 = (byte) (time.month + 1);
            byte b5 = (byte) time.monthDay;
            byte b6 = (byte) time.hour;
            byte b7 = (byte) time.minute;
            z.k.s(227, 10, -53, 0, b6, b7, time.second, 0, b2, b3, b4, b5, 0);
            wj wjVar = wj.this;
            if (wjVar.f11768s != b7) {
                wjVar.f11768s = b7;
                switch (pt.f9191a) {
                    case 197052:
                    case 721340:
                    case 852412:
                    case 1114556:
                    case 1180092:
                    case 1900988:
                    case 2818494:
                    case 3080636:
                    case 3277244:
                        z.k.s(227, 2, 36, 13, 38);
                        break;
                    case 262588:
                    case 917948:
                    case 983484:
                    case 1049020:
                        z.k.s(227, 2, 36, 16, 38);
                        break;
                    case 262590:
                        z.k.s(227, 2, 36, 18, 38);
                        break;
                    case 328126:
                        z.k.s(227, 2, 36, 19, 38);
                        break;
                    case 393662:
                    case 1245628:
                    case 1311164:
                    case 2752958:
                        z.k.s(227, 2, 36, 12, 38);
                        break;
                    case 655806:
                        z.k.s(227, 2, 36, 20, 38);
                        break;
                    case 917950:
                        z.k.s(227, 2, 36, 10, 38);
                        break;
                    case 1376702:
                    case 1704379:
                        z.k.s(227, 2, 36, 10, 38);
                        break;
                    case 1704382:
                    case 1769918:
                    case 1835454:
                        z.k.s(227, 2, 36, 21, 38);
                        break;
                    case 1835452:
                        z.k.s(227, 2, 36, 17, 38);
                        break;
                    case 3408318:
                    case 3473854:
                        z.k.s(227, 2, 36, 22, 38);
                        break;
                    case 7799227:
                        z.k.s(227, 2, 36, 11, 38);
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
            st.y(wj.this.f11774y);
            wj wjVar = wj.this;
            wjVar.f11770u = 10;
            wjVar.f11755f = 0;
            wjVar.f11756g = 0;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            wj wjVar = wj.this;
            int i2 = wjVar.f11770u - 1;
            wjVar.f11770u = i2;
            if (i2 <= 0) {
                st.p0(wjVar.f11774y);
                wj.this.f11770u = 10;
            }
            if (u0.b.f17301a0 == 1) {
                if (i2 % 4 == 0) {
                    z.k.s(227, 3, 106, 5, 1, 49);
                }
                if (wj.this.f11770u % 4 == 1) {
                    z.k.s(227, 3, 106, 5, 1, 97);
                }
                if (wj.this.f11770u % 4 == 2) {
                    z.k.s(227, 3, 106, 5, 1, 26);
                }
                if (wj.this.f11770u % 4 == 3) {
                    z.k.s(227, 3, 106, 5, 1, 98);
                }
                int i3 = pt.f9191a;
                if (i3 == 3408318 || i3 == 3473854) {
                    if (SystemProperties.get("persist.syu.customVin", "null") != null) {
                        wj.this.f11772w = SystemProperties.get("persist.syu.customVin", "null");
                        a.f.p().t(LogType.CANBUS, "get persist.syu.customVin 111 =" + wj.this.f11772w + "VINpin.length() = " + wj.this.f11772w.length());
                    } else {
                        wj wjVar2 = wj.this;
                        wjVar2.f11772w = wjVar2.e3("vin.txt");
                    }
                    if (wj.this.f11772w != null) {
                        a.f.p().t(LogType.CANBUS, "readFromAppPrivateDirectory 111 =" + wj.this.f11772w + "VINpin.length() = " + wj.this.f11772w.length());
                        if (wj.this.f11772w.length() >= 8) {
                            z.k.s(227, 8, 93, wj.this.f11772w.codePointAt(0), wj.this.f11772w.codePointAt(1), wj.this.f11772w.codePointAt(2), wj.this.f11772w.codePointAt(3), wj.this.f11772w.codePointAt(4), wj.this.f11772w.codePointAt(5), wj.this.f11772w.codePointAt(6), wj.this.f11772w.codePointAt(7));
                        }
                    } else {
                        a.f.p().t(LogType.CANBUS, "readFromAppPrivateDirectory 111 = nulllllllll");
                    }
                }
                switch (pt.f9191a) {
                    case 197052:
                    case 721340:
                    case 852412:
                    case 1114556:
                    case 1180092:
                    case 1900988:
                    case 2818494:
                    case 3080636:
                    case 3277244:
                        z.k.s(227, 2, 36, 13, 38);
                        break;
                    case 262588:
                    case 917948:
                    case 983484:
                    case 1049020:
                        z.k.s(227, 2, 36, 16, 38);
                        break;
                    case 262590:
                        z.k.s(227, 2, 36, 18, 38);
                        break;
                    case 328126:
                        z.k.s(227, 2, 36, 19, 38);
                        break;
                    case 393662:
                    case 1245628:
                    case 1311164:
                    case 2752958:
                        z.k.s(227, 2, 36, 12, 38);
                        break;
                    case 655806:
                        z.k.s(227, 2, 36, 20, 38);
                        break;
                    case 917950:
                        z.k.s(227, 2, 36, 10, 38);
                        break;
                    case 1376702:
                    case 1704379:
                        z.k.s(227, 2, 36, 10, 38);
                        break;
                    case 1704382:
                    case 1769918:
                    case 1835454:
                        z.k.s(227, 2, 36, 21, 38);
                        break;
                    case 1835452:
                        z.k.s(227, 2, 36, 17, 38);
                        break;
                    case 3408318:
                    case 3473854:
                        z.k.s(227, 2, 36, 22, 38);
                        break;
                    case 7799227:
                        z.k.s(227, 2, 36, 11, 38);
                        break;
                }
            }
        }
    }

    public static int c3(String str, int i2) {
        if (str != null && !ProxyProperties.LOCAL_EXCL_LIST.equals(str.trim())) {
            try {
                Intent intent = new Intent(str);
                intent.putExtra(str, i2);
                d3(intent);
                o1.b0.f("activityByIntentName " + str);
                App.c().startActivity(intent);
                return 2;
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public static void d3(Intent intent) {
        intent.addFlags(270532608);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        int i2 = iArr[0];
        a.f.p().t(LogType.CANBUS, "Air codeCmd = " + iArr[0] + "      value = " + iArr[1]);
        if (i2 == 41) {
            if (iArr[1] == 0) {
                int[] iArr2 = pt.f9203g;
                if (iArr2[27] == -3) {
                    z.k.s(227, 2, 61, 37, 62);
                    return;
                }
                if (iArr2[27] == -2) {
                    return;
                }
                int i3 = iArr2[27] - 2;
                if (i3 <= 36) {
                    z.k.s(227, 2, 61, 37, 254);
                    return;
                } else {
                    z.k.s(227, 2, 61, 37, i3);
                    return;
                }
            }
            if (iArr[1] == 1) {
                int[] iArr3 = pt.f9203g;
                if (iArr3[27] == -3) {
                    return;
                }
                if (iArr3[27] == -2) {
                    z.k.s(227, 2, 61, 37, 38);
                    return;
                }
                int i4 = iArr3[27] + 2;
                if (i4 >= 64) {
                    z.k.s(227, 2, 61, 37, 255);
                    return;
                }
                z.k.s(227, 2, 61, 37, i4);
            }
            return;
        }
        if (i2 == 55) {
            if (iArr[1] <= 32) {
                z.k.s(227, 2, 61, 37, 254);
                return;
            } else if (iArr[1] >= 64) {
                z.k.s(227, 2, 61, 37, 255);
                return;
            } else {
                z.k.s(227, 2, 61, 37, iArr[1]);
                return;
            }
        }
        if (i2 == 59) {
            int i5 = iArr[1];
            if (i5 == 1) {
                if (this.f11759j != 3) {
                    a3(29);
                    return;
                }
                return;
            } else if (i5 == 2) {
                if (this.f11759j != 1) {
                    a3(26);
                    return;
                }
                return;
            } else if (i5 == 3) {
                if (this.f11759j != 2) {
                    a3(27);
                    return;
                }
                return;
            } else {
                if (i5 == 5 && this.f11759j != 4) {
                    a3(28);
                    return;
                }
                return;
            }
        }
        if (i2 == 68) {
            if (iArr[1] == 1) {
                z.k.s(227, 4, 111, 28, 0, 255, 255);
                return;
            }
            if (iArr[1] == 2) {
                z.k.s(227, 4, 111, 28, 1, 255, 255);
                return;
            }
            if (iArr[1] == 3) {
                z.k.s(227, 4, 111, 29, 0, 255, 255);
                return;
            }
            if (iArr[1] == 4) {
                z.k.s(227, 4, 111, 29, 1, 255, 255);
                return;
            }
            if (iArr[1] == 5) {
                z.k.s(227, 4, 111, 30, 0, 255, 255);
                return;
            }
            if (iArr[1] == 6) {
                z.k.s(227, 4, 111, 30, 1, 255, 255);
                return;
            }
            if (iArr[1] == 7) {
                z.k.s(227, 4, 111, 31, 0, 255, 255);
                return;
            }
            if (iArr[1] == 8) {
                z.k.s(227, 4, 111, 31, 1, 255, 255);
                return;
            }
            if (iArr[1] == 9) {
                z.k.s(227, 4, 111, 32, 0, 255, 255);
                return;
            }
            if (iArr[1] == 10) {
                z.k.s(227, 4, 111, 32, 1, 255, 255);
                return;
            }
            if (iArr[1] == 11) {
                z.k.s(227, 4, 111, 28, 0, 255, 255);
                z.k.s(227, 4, 111, 29, 0, 255, 255);
                z.k.s(227, 4, 111, 30, 0, 255, 255);
                z.k.s(227, 4, 111, 31, 0, 255, 255);
                z.k.s(227, 4, 111, 32, 0, 255, 255);
                return;
            }
            if (iArr[1] == 12) {
                z.k.s(227, 4, 111, 28, 1, 255, 255);
                z.k.s(227, 4, 111, 29, 1, 255, 255);
                z.k.s(227, 4, 111, 30, 1, 255, 255);
                z.k.s(227, 4, 111, 31, 1, 255, 255);
                z.k.s(227, 4, 111, 32, 1, 255, 255);
                return;
            }
            return;
        }
        switch (i2) {
            case 33:
                if (iArr[1] == 0) {
                    if (pt.f9203g[10] == 1) {
                        a3(1);
                    }
                } else if (pt.f9203g[10] == 0) {
                    a3(1);
                }
                break;
            case 34:
                if (iArr[1] == 0) {
                    if (pt.f9203g[11] == 1) {
                        a3(2);
                    }
                } else if (pt.f9203g[11] == 0) {
                    a3(2);
                }
                break;
            case 35:
                if (iArr[1] == 0) {
                    if (pt.f9203g[13] == 1) {
                        a3(4);
                    }
                } else if (pt.f9203g[13] == 0) {
                    a3(4);
                }
                break;
            case 36:
                if (iArr[1] == 0) {
                    if (pt.f9203g[65] == 1) {
                        a3(5);
                    }
                } else if (pt.f9203g[65] == 0) {
                    a3(5);
                }
                break;
            case 37:
                if (iArr[1] == 0) {
                    if (pt.f9203g[16] == 1) {
                        a3(42);
                    }
                } else if (pt.f9203g[16] == 0) {
                    a3(42);
                }
                break;
            case 38:
                if (iArr[1] == 1) {
                    if (pt.f9203g[12] == 0) {
                        a3(7);
                    }
                    break;
                } else if (iArr[1] == 0 && pt.f9203g[12] == 1) {
                    a3(7);
                    break;
                }
                break;
            case 39:
                if (iArr[1] == -1) {
                    a3(11);
                } else if (iArr[1] != -2) {
                    z.k.s(227, 2, 61, 39, iArr[1]);
                } else {
                    a3(12);
                }
                break;
            default:
                switch (i2) {
                    case 43:
                        a3(78);
                        break;
                    case 44:
                        a3(79);
                        break;
                    case 45:
                        z.k.s(227, 2, 61, 39, 7);
                        break;
                    case 46:
                        int[] iArr4 = pt.f9203g;
                        if (iArr4[27] != -3) {
                            if (iArr4[27] != -2) {
                                int i6 = iArr4[27] + 10;
                                if (i6 < 64) {
                                    z.k.s(227, 2, 61, 37, i6);
                                } else {
                                    z.k.s(227, 2, 61, 37, 255);
                                }
                            } else {
                                z.k.s(227, 2, 61, 37, 46);
                            }
                            break;
                        }
                        break;
                    case 47:
                        int[] iArr5 = pt.f9203g;
                        if (iArr5[27] == -3) {
                            z.k.s(227, 2, 61, 37, 54);
                            break;
                        } else if (iArr5[27] != -2) {
                            int i7 = iArr5[27] - 10;
                            if (i7 > 36) {
                                z.k.s(227, 2, 61, 37, i7);
                            } else {
                                z.k.s(227, 2, 61, 37, 254);
                            }
                            break;
                        }
                        break;
                    case 48:
                        z.k.s(227, 2, 61, 37, 255);
                        break;
                    case 49:
                        z.k.s(227, 2, 61, 37, 254);
                        break;
                    case 50:
                        if (iArr[1] == 0) {
                            if (pt.f9203g[17] == 1) {
                                a3(44);
                            }
                        } else if (pt.f9203g[17] == 0) {
                            a3(44);
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8830g = 1;
        otVar.f8829f = 0;
        otVar.f8838o = 1;
        otVar.f8832i = 1;
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
        int i2 = pt.f9191a;
        switch (i2) {
            case 197052:
            case 262588:
            case 328126:
            case 393662:
            case 721340:
            case 852412:
            case 917948:
            case 917950:
            case 983484:
            case 1049020:
            case 1114556:
            case 1180092:
            case 1245628:
            case 1311164:
            case 1704382:
            case 1769918:
            case 1900988:
            case 2752956:
            case 3080636:
            case 3277244:
            case 3408318:
            case 3473854:
                this.f8513a.f8832i = 0;
                break;
            case 1376702:
                this.f8513a.f8831h = 2;
                break;
        }
        if (i2 == 2752956) {
            e.e.f1659b.a(this.f11767r, 0);
            z.c.f18180d.a(this.f11766q, 0);
        }
        u0.c.f17381m.a(this.f11771v, 1);
        st.A(this.f11769t);
        this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 55, 56, 68};
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int[][] iArr2;
        int i9;
        byte b2 = bArr[i2 + 1];
        if (b2 == -24) {
            if (st.l0()) {
                return;
            }
            if (bArr[i2 + 5] == 1) {
                st.z0(Process.MEDIA_UID, 2);
                st.a(1);
                return;
            }
            st.a(0);
        }
        if (b2 == -19) {
            st.z0(106, (bArr[i2 + 4] & 255) + (bArr[i2 + 9] & 255));
            st.z0(107, (bArr[i2 + 5] & 255) + (bArr[i2 + 10] & 255));
            st.z0(108, (bArr[i2 + 6] & 255) + (bArr[i2 + 11] & 255));
            st.z0(109, (bArr[i2 + 7] & 255) + (bArr[i2 + 12] & 255));
            st.z0(110, bArr[i2 + 14] & 255);
            st.z0(111, bArr[i2 + 15] & 255);
            st.z0(112, bArr[i2 + 16] & 255);
            st.z0(113, bArr[i2 + 17] & 255);
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 26) {
            int i10 = (((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255)) / 10;
            o1.x[] xVarArr = pt.f9201f;
            o1.x.C(xVarArr, 1031, new int[]{i10}, null, null);
            o1.x.C(xVarArr, 1049, new int[]{1, i10}, null, null);
            st.i(bArr[i2 + 9] & 255, 255 & bArr[i2 + 8], true, 700);
            int i11 = i2 + 4;
            l0.c0.N1((bArr[i11] >> 0) & 1, (bArr[i11] >> 1) & 1, (bArr[i11] >> 2) & 1);
            byte b3 = bArr[i2 + 3];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (b3 >> 7) & 1);
                st.z0(1, (b3 >> 6) & 1);
            } else {
                st.z0(1, (b3 >> 7) & 1);
                st.z0(2, (b3 >> 6) & 1);
            }
            st.z0(3, (b3 >> 5) & 1);
            st.z0(4, (b3 >> 4) & 1);
            st.z0(5, (b3 >> 3) & 1);
            st.z0(0, (b3 >> 2) & 1);
            return;
        }
        if (b2 == 65) {
            if (pt.f9191a != 1835452) {
                u0.d.R2(l0.c0.T0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.T0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.T0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.T0(bArr[i2 + 5] & 255));
            } else {
                u0.d.R2(l0.c0.U0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.U0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.U0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.U0(bArr[i2 + 5] & 255));
            }
            u0.d.D2(l0.c0.T0(bArr[i2 + 6] & 255));
            u0.d.E2(l0.c0.T0(bArr[i2 + 7] & 255));
            u0.d.F2(l0.c0.T0(bArr[i2 + 8] & 255));
            u0.d.G2(l0.c0.T0(bArr[i2 + 9] & 255));
            return;
        }
        if (b2 == 72) {
            st.z0(110, bArr[i2 + 2] & 255);
            st.z0(111, bArr[i2 + 3] & 255);
            st.z0(112, bArr[i2 + 4] & 255);
            st.z0(113, bArr[i2 + 5] & 255);
            st.z0(106, bArr[i2 + 6] & 255);
            st.z0(107, bArr[i2 + 7] & 255);
            st.z0(108, bArr[i2 + 8] & 255);
            st.z0(109, bArr[i2 + 9] & 255);
            return;
        }
        if (b2 == 118) {
            int i12 = i2 + 2;
            if (this.f11763n != ((bArr[i12] >> 4) & 15)) {
                if (((bArr[i12] >> 4) & 15) == 0) {
                    if (this.f11764o) {
                        y0.h.t0(this.f11765p);
                    }
                    this.f11764o = false;
                } else if (y0.f.f18032c <= 5 || y0.f.f18050i != 0) {
                    this.f11765p = y0.f.f18032c;
                } else {
                    this.f11764o = true;
                    this.f11765p = y0.f.f18032c;
                    y0.h.t0(5);
                }
                this.f11763n = (bArr[i12] >> 4) & 15;
            }
            o1.x.C(pt.f9201f, 1049, new int[]{24, (bArr[i2 + 3] >> 5) & 3}, null, null);
            return;
        }
        if (b2 == 33) {
            if (pt.a()) {
                this.f11753d = bArr[i2 + 2] & 255;
                byte b4 = bArr[i2 + 3];
                int i13 = 0;
                while (true) {
                    iArr = this.f11758i;
                    if (i13 >= iArr.length) {
                        break;
                    }
                    int i14 = this.f11753d;
                    if (i14 == iArr[i13][0]) {
                        if (i14 == 0) {
                            break;
                        }
                        this.f11754e = i13;
                        break;
                    }
                    i13++;
                }
                if ((b4 & 255) != 0) {
                    if (i13 < iArr.length) {
                        l0.b0.l0(iArr[i13][1], 0);
                        return;
                    }
                    return;
                }
                int i15 = this.f11754e;
                if (i15 < iArr.length) {
                    i4 = 255;
                    if (i15 != 255) {
                        l0.b0.l0(iArr[i15][1], 1);
                    }
                } else {
                    i4 = 255;
                }
                this.f11754e = i4;
                return;
            }
            return;
        }
        if (b2 == 34) {
            if (pt.a()) {
                byte b5 = bArr[i2 + 2];
                byte b6 = bArr[i2 + 3];
                if (b5 != 1) {
                    if (b5 == 2 && b6 != (i5 = this.f11756g)) {
                        if (b6 > i5) {
                            for (int i16 = 0; i16 < b6 - this.f11756g; i16++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                        } else if (b6 < i5) {
                            for (int i17 = 0; i17 < this.f11756g - b6; i17++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                        }
                        this.f11756g = b6;
                        return;
                    }
                    return;
                }
                int i18 = this.f11755f;
                if (b6 != i18) {
                    if (b6 > i18) {
                        for (int i19 = 0; i19 < b6 - this.f11755f; i19++) {
                            l0.b0.l0(7, 0);
                        }
                        l0.b0.l0(7, 1);
                    } else if (b6 < i18) {
                        for (int i20 = 0; i20 < this.f11755f - b6; i20++) {
                            l0.b0.l0(8, 0);
                        }
                        l0.b0.l0(8, 1);
                    }
                    this.f11755f = b6;
                    return;
                }
                return;
            }
            return;
        }
        if (b2 == 49) {
            byte b7 = bArr[i2 + 2];
            byte b8 = bArr[i2 + 3];
            byte b9 = bArr[i2 + 4];
            byte b10 = bArr[i2 + 6];
            byte b11 = bArr[i2 + 7];
            byte b12 = bArr[i2 + 8];
            int i21 = (b7 >> 6) & 1;
            st.z0(10, i21);
            o1.x[] xVarArr2 = pt.f9201f;
            o1.x.C(xVarArr2, 10, new int[]{i21}, null, null);
            st.z0(68, (b7 >> 1) & 1);
            st.z0(53, (b7 >> 2) & 1);
            int i22 = (b7 >> 0) & 1;
            st.z0(11, i22);
            int i23 = (b8 >> 4) & 1;
            st.z0(12, i23);
            st.z0(13, (b8 >> 3) & 1);
            int i24 = (b9 >> 4) & 1;
            ToolsJni.cmd_16_set_led_colors(((i22 << 1) & 2) | (i24 & 1) | ((i23 << 2) & 4), 1);
            st.z0(17, (b9 >> 7) & 1);
            st.z0(16, (b9 >> 6) & 1);
            st.z0(38, (b9 >> 5) & 1);
            st.z0(65, i24);
            o1.x.C(xVarArr2, 65, new int[]{i24}, null, null);
            int i25 = b10 & 255;
            this.f11759j = i25;
            if (i25 != 1) {
                if (i25 == 2) {
                    i6 = 0;
                    i8 = 1;
                } else if (i25 == 3) {
                    i6 = 0;
                    i8 = 0;
                    i7 = 1;
                } else if (i25 != 4) {
                    i6 = 0;
                    i8 = 0;
                } else {
                    i8 = 0;
                    i6 = 1;
                    i7 = 1;
                }
                i7 = i8;
            } else {
                i6 = 0;
                i7 = 0;
                i8 = 1;
            }
            st.z0(18, i6);
            st.z0(19, i8);
            st.z0(20, i7);
            st.z0(77, i25);
            o1.x.C(xVarArr2, 77, new int[]{i25}, null, null);
            int i26 = b11 & 255;
            st.z0(21, i26);
            o1.x.C(xVarArr2, 21, new int[]{i26}, null, null);
            int i27 = b12 & 255;
            if (pt.f9191a == 328126) {
                st.z0(27, i27);
            } else {
                if (i27 == 254) {
                    st.z0(27, -2);
                } else if (i27 != 255) {
                    st.z0(27, i27);
                } else {
                    st.z0(27, -3);
                }
                o1.x.C(xVarArr2, 27, new int[]{pt.f9203g[27]}, null, null);
            }
            if (((bArr[i2 + 5] >> 7) & 1) == 1) {
                switch (pt.f9191a) {
                    case 197052:
                    case 1180092:
                    case 1900988:
                    case 3080636:
                    case 3408318:
                    case 3473854:
                        if (App.c().getResources().getConfiguration().orientation == 1) {
                            if (!st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheNissanAirControlAct")) {
                                l0.b0.l0(62, 0);
                                l0.b0.l0(62, 1);
                            } else if (st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheNissanAirControlAct")) {
                                l0.b0.l0(6, 0);
                                l0.b0.l0(6, 1);
                            }
                        } else if (!st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheNissanAirControlAct_HP")) {
                            l0.b0.l0(62, 0);
                            l0.b0.l0(62, 1);
                        } else if (st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheNissanAirControlAct_HP")) {
                            l0.b0.l0(6, 0);
                            l0.b0.l0(6, 1);
                        }
                        break;
                    case 262588:
                    case 721340:
                    case 852412:
                    case 917948:
                    case 983484:
                    case 1049020:
                    case 1114556:
                    case 3277244:
                        if (!st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheNissanAirControlAct")) {
                            l0.b0.l0(62, 0);
                            l0.b0.l0(62, 1);
                        } else if (st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheNissanAirControlAct")) {
                            l0.b0.l0(6, 0);
                            l0.b0.l0(6, 1);
                        }
                        break;
                    case 393662:
                    case 917950:
                    case 1245628:
                    case 1311164:
                    case 1704382:
                    case 1769918:
                        if (!st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheNissanAirControlAct_HP")) {
                            l0.b0.l0(62, 0);
                            l0.b0.l0(62, 1);
                        } else if (st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheNissanAirControlAct_HP")) {
                            l0.b0.l0(6, 0);
                            l0.b0.l0(6, 1);
                        }
                        break;
                    default:
                        if (!SystemProperties.getBoolean("persist.fyt.showduduair", false)) {
                            if (!st.j0().equals("com.syu.carinfo.air.Air_Activity_All_NewAdd_HP")) {
                                l0.b0.l0(62, 0);
                                l0.b0.l0(62, 1);
                            } else if (st.j0().equals("com.syu.carinfo.air.Air_Activity_All_NewAdd_HP")) {
                                l0.b0.l0(6, 0);
                                l0.b0.l0(6, 1);
                            }
                        }
                        break;
                }
            }
            return;
        }
        if (b2 == 50) {
            st.z0(102, bArr[i2 + 8] & 255);
            st.z0(103, bArr[i2 + 9] & 255);
            st.z0(104, bArr[i2 + 11] & 255);
            int i28 = bArr[i2 + 10] & 255;
            if (i28 == 0) {
                u0.d.A3(0);
                return;
            } else {
                u0.d.A3((i28 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                return;
            }
        }
        if (b2 == 97) {
            int i29 = i2 + 2;
            st.z0(116, (bArr[i29] >> 7) & 1);
            st.z0(117, (bArr[i29] >> 6) & 1);
            st.z0(118, (bArr[i29] >> 5) & 1);
            st.z0(119, (bArr[i29] >> 4) & 1);
            st.z0(125, (bArr[i29] >> 3) & 1);
            st.z0(159, (bArr[i29] >> 2) & 1);
            st.z0(126, (bArr[i29] >> 0) & 3);
            int i30 = i2 + 3;
            st.z0(160, (bArr[i30] >> 4) & 7);
            st.z0(127, (bArr[i30] >> 2) & 3);
            int i31 = i2 + 4;
            st.z0(161, (bArr[i31] >> 7) & 1);
            st.z0(128, (bArr[i31] >> 3) & 7);
            int i32 = i2 + 5;
            st.z0(124, (bArr[i32] >> 7) & 1);
            st.z0(129, (bArr[i32] >> 5) & 3);
            st.z0(130, (bArr[i32] >> 4) & 1);
            st.z0(131, (bArr[i32] >> 3) & 1);
            st.z0(132, (bArr[i32] >> 2) & 1);
            st.z0(133, (bArr[i32] >> 1) & 1);
            st.z0(134, (bArr[i32] >> 0) & 1);
            int i33 = i2 + 6;
            st.z0(135, (bArr[i33] >> 7) & 1);
            st.z0(136, (bArr[i33] >> 0) & 127);
            int i34 = i2 + 7;
            st.z0(137, (bArr[i34] >> 7) & 1);
            st.z0(138, (bArr[i34] >> 5) & 3);
            st.z0(139, (bArr[i34] >> 4) & 1);
            st.z0(140, (bArr[i34] >> 3) & 1);
            st.z0(141, (bArr[i34] >> 0) & 7);
            int i35 = i2 + 8;
            st.z0(142, 255 & bArr[i35]);
            int i36 = i2 + 9;
            st.z0(143, (bArr[i36] >> 6) & 3);
            st.z0(144, (bArr[i36] >> 4) & 3);
            st.z0(145, (bArr[i36] >> 3) & 1);
            st.z0(146, (bArr[i36] >> 1) & 3);
            if (((bArr[i30] >> 7) & 1) == 1 && !o1.u.Z()) {
                c3(a.b.E, 1);
            }
            if (this.f11761l != ((bArr[i33] >> 7) & 1)) {
                int i37 = (bArr[i33] >> 7) & 1;
                this.f11761l = i37;
                if (i37 == 1 && !o1.u.Z()) {
                    c3(a.b.E, 2);
                }
            }
            int i38 = (bArr[i31] >> 6) & 1;
            int i39 = this.f11762m;
            if (i39 != i38) {
                if (i38 != 0) {
                    if (y0.f.f18050i != 1) {
                        this.f11765p = y0.f.f18032c;
                        y0.h.t0(0);
                    }
                } else if (i39 == 1 && i38 == 0) {
                    y0.h.t0(this.f11765p);
                }
                this.f11762m = i38;
            }
            o1.x.C(pt.f9201f, 1049, new int[]{25, bArr[i29], bArr[i30], bArr[i31], bArr[i32], bArr[i33], bArr[i34], bArr[i35], bArr[i36]}, null, null);
            return;
        }
        if (b2 == 98) {
            int i40 = i2 + 2;
            st.z0(147, (bArr[i40] >> 7) & 1);
            st.z0(148, (bArr[i40] >> 4) & 7);
            st.z0(149, (bArr[i40] >> 1) & 7);
            int i41 = i2 + 3;
            st.z0(150, (bArr[i41] >> 7) & 1);
            st.z0(151, (bArr[i41] >> 4) & 7);
            st.z0(152, (bArr[i41] >> 0) & 15);
            int i42 = i2 + 4;
            st.z0(153, (bArr[i42] >> 7) & 1);
            st.z0(154, (bArr[i42] >> 6) & 1);
            st.z0(155, (bArr[i42] >> 5) & 1);
            st.z0(156, (bArr[i42] >> 4) & 1);
            st.z0(157, (bArr[i42] >> 3) & 1);
            st.z0(158, (bArr[i42] >> 2) & 1);
            o1.x.C(pt.f9201f, 1049, new int[]{36, bArr[i40], bArr[i41], bArr[i42], bArr[i2 + 5], bArr[i2 + 6]}, null, null);
            return;
        }
        switch (b2) {
            case 17:
                byte b13 = bArr[i2 + 4];
                byte b14 = bArr[i2 + 5];
                this.f11752c = b13 & 255;
                int i43 = 0;
                while (true) {
                    iArr2 = this.f11757h;
                    if (i43 < iArr2.length) {
                        int i44 = this.f11752c;
                        if (i44 != iArr2[i43][0]) {
                            i43++;
                        } else if (i44 != 0) {
                            this.f11751b = i43;
                        }
                    }
                }
                int i45 = this.f11752c;
                if (i45 == 4) {
                    if ((b14 & 255) == 1) {
                        if (pt.f9191a == 328126) {
                            int i46 = h0.c.E;
                            if (i46 == 3 || i46 == 4 || i46 == 5) {
                                l0.b0.l0(26, 0);
                                l0.b0.l0(26, 1);
                            } else if (u0.i.l3().r3()) {
                                l0.b0.l0(26, 0);
                                l0.b0.l0(26, 1);
                            } else {
                                l0.b0.l0(13, 0);
                                l0.b0.l0(13, 1);
                            }
                        } else {
                            l0.b0.l0(13, 0);
                            l0.b0.l0(13, 1);
                        }
                    }
                    break;
                } else if (i45 == 6) {
                    if ((b14 & 255) == 1) {
                        int i47 = pt.f9191a;
                        if (i47 == 197052 || i47 == 262588 || i47 == 721340 || i47 == 852412 || i47 == 197052 || i47 == 262588 || i47 == 721340 || i47 == 3277244 || i47 == 917948 || i47 == 983484 || i47 == 1049020 || i47 == 3408318 || i47 == 3473854 || i47 == 1114556 || i47 == 3080636 || i47 == 1180092 || i47 == 1900988 || i47 == 1245628 || i47 == 1311164 || i47 == 393662 || i47 == 917950 || i47 == 1704382 || i47 == 1769918) {
                            int i48 = h0.c.E;
                            if (i48 == 3 || i48 == 4 || i48 == 5) {
                                l0.b0.l0(26, 0);
                                l0.b0.l0(26, 1);
                            } else if (u0.i.l3().r3()) {
                                l0.b0.l0(26, 0);
                                l0.b0.l0(26, 1);
                            } else {
                                l0.b0.l0(12, 0);
                                l0.b0.l0(12, 1);
                            }
                        } else {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        }
                    }
                    break;
                } else if ((b14 & 255) == 1 && (i9 = this.f11751b) < iArr2.length && i9 != 255) {
                    l0.b0.l0(iArr2[i9][1], 0);
                    l0.b0.l0(this.f11757h[this.f11751b][1], 1);
                    break;
                }
                break;
            case 18:
                byte b15 = bArr[i2 + 4];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (b15 >> 7) & 1);
                    st.z0(1, (b15 >> 6) & 1);
                } else {
                    st.z0(1, (b15 >> 7) & 1);
                    st.z0(2, (b15 >> 6) & 1);
                }
                st.z0(3, (b15 >> 5) & 1);
                st.z0(4, (b15 >> 4) & 1);
                st.z0(5, (b15 >> 3) & 1);
                break;
            case 19:
                st.z0(99, (((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255)) & 65535);
                st.z0(100, (((bArr[i2 + 4] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255)) & 16777215);
                st.z0(101, ((bArr[i2 + 11] & 255) | ((bArr[i2 + 10] << 8) & 65280)) & 65535);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f11771v);
        l0.b0.p0(this.f11774y);
        st.r0(this.f11769t);
        e.e.f1659b.d(this.f11767r);
        z.c.f18180d.d(this.f11766q);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 162) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        int i3 = 6;
        if (i2 == 0) {
            z.k.s(227, 4, 111, (byte) iArr[0], (byte) iArr[1], 255, 255);
        }
        if (i2 == 1) {
            z.k.s(227, 2, 61, (byte) iArr[0], (byte) iArr[1]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 3, 106, 5, 1, iArr[0]);
            return;
        }
        if (i2 == 1003) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            a.f.p().t(LogType.CANBUS, "FinalCanbus.C_CHANGE_PANORAMA --- " + iArr[0]);
            if (iArr[0] == 0) {
                if (u0.b.f17342o == 0) {
                    z.k.s(227, 2, i.a.Theme_dialogTitleDecorLayout, 1, 1);
                    a.i.a0(100L);
                    z.k.s(227, 2, i.a.Theme_dialogTitleDecorLayout, 1, 0);
                    return;
                }
                return;
            }
            if (u0.b.f17342o == 1) {
                z.k.s(227, 2, i.a.Theme_dialogTitleDecorLayout, 1, 1);
                a.i.a0(100L);
                z.k.s(227, 2, i.a.Theme_dialogTitleDecorLayout, 1, 0);
                return;
            }
            return;
        }
        if (i2 == 1005) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            a.f.p().t(LogType.CANBUS, "FinalCanbus.C_CAMERA_MODE --- " + iArr[0]);
            int i4 = iArr[0];
            if (i4 != 1) {
                if (i4 == 2) {
                    i3 = 2;
                } else if (i4 == 3) {
                    i3 = 4;
                } else if (i4 != 4) {
                    i3 = i4 != 9 ? 0 : 3;
                } else {
                    i3 = 5;
                }
            }
            z.k.s(227, 2, i.a.Theme_dialogTitleDecorLayout, i3, 1);
            a.i.a0(100L);
            z.k.s(227, 2, i.a.Theme_dialogTitleDecorLayout, i3, 0);
            return;
        }
        if (i2 == 1040) {
            a.f.p().t(LogType.CANBUS, "FinalCanbus.C_CMD_6606 --- " + o1.b0.e(iArr, 0, iArr.length));
            int i5 = iArr[0];
            if (i5 != 1) {
                if (i5 == 25) {
                    z.k.s(227, 4, 111, iArr[1], iArr[2], iArr[3], iArr[4]);
                    return;
                } else {
                    if (i5 != 26) {
                        return;
                    }
                    z.k.s(227, 3, 106, 5, 1, iArr[1]);
                    return;
                }
            }
            switch (pt.f9191a) {
                case 197052:
                case 262588:
                case 393662:
                case 721340:
                case 852412:
                case 917948:
                case 917950:
                case 983484:
                case 1049020:
                case 1114556:
                case 1180092:
                case 1245628:
                case 1311164:
                case 1704382:
                case 1769918:
                case 1900988:
                case 2752956:
                case 3080636:
                case 3277244:
                case 3408318:
                case 3473854:
                    if (!st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheNissanAirControlAct_HP")) {
                        l0.b0.l0(62, 0);
                        l0.b0.l0(62, 1);
                    } else if (st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheNissanAirControlAct_HP")) {
                        l0.b0.l0(6, 0);
                        l0.b0.l0(6, 1);
                    }
                    break;
            }
        }
        switch (i2) {
            case 5:
                if (!st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheNissanAirControlAct")) {
                    st.z0(120, iArr[0]);
                } else {
                    st.z0(120, 0);
                }
                break;
            case 6:
                if (!st.j0().equals("com.syu.carinfo.xp.ziyouguang.WCYuncheNissanAirControlAct")) {
                    st.z0(121, iArr[0]);
                } else {
                    st.z0(121, 0);
                }
                break;
            case 7:
                st.z0(122, iArr[0]);
                break;
            case 8:
                st.z0(123, iArr[0]);
                break;
            case 9:
                int i6 = iArr[0];
                if (i6 == 1) {
                    o1.u.f("com.android.launcher14.ShowAllApp");
                    a.f.p().t(LogType.CANBUS, " Rcv cmd com.android.launcher14.ShowAllApp");
                    break;
                } else if (i6 == 2) {
                    if (!a.f.v().isShowing()) {
                        a.f.v().show();
                    } else {
                        a.f.v().hide();
                    }
                    break;
                } else if (i6 == 3) {
                    l0.b0.l0(55, 0);
                    l0.b0.l0(55, 1);
                    break;
                }
                break;
        }
    }

    public final void a3(int i2) {
        z.k.s(227, 2, 61, i2, 1);
        a.i.a0(100L);
        z.k.s(227, 2, 61, i2, 0);
    }

    public String e3(String str) {
        File file = new File(this.f11773x + "/" + str);
        if (!file.exists()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb.toString();
                            bufferedReader.close();
                            fileInputStream.close();
                            return string;
                        }
                        sb.append(line);
                        sb.append("\n");
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                fileInputStream.close();
                throw th4;
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
