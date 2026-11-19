package g0;

import android.net.ProxyProperties;
import android.util.Log;
import android.util.SparseArray;
import app.App;
import com.syu.jni.ToolsJni;
import com.syu.ms.R;
import f0.c;
import java.util.Arrays;
import o1.n;
import o1.s0;
import o1.x;

/* JADX INFO: loaded from: classes.dex */
public class b extends f0.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n f2427g;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int[] f2440t;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2428h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2430j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2431k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2432l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2433m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2434n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2435o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public SparseArray<a> f2436p = new SparseArray<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public q1.b f2437q = new q1.b(0, 5);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2438r = 10;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2439s = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f2441u = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f2429i = c.X2();

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2443b = ProxyProperties.LOCAL_EXCL_LIST;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f2444c = ProxyProperties.LOCAL_EXCL_LIST;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f2445d = ProxyProperties.LOCAL_EXCL_LIST;

        public a(int i2) {
            this.f2442a = i2;
        }

        public void a() {
            b(ProxyProperties.LOCAL_EXCL_LIST, ProxyProperties.LOCAL_EXCL_LIST, ProxyProperties.LOCAL_EXCL_LIST);
        }

        public void b(String str, String str2, String str3) {
            this.f2443b = str;
            this.f2444c = str2;
            this.f2445d = str3;
            b.this.f2429i.H0(10, new int[]{this.f2442a}, null, new String[]{str, str2, str3});
        }
    }

    public b(n nVar) {
        this.f2440t = null;
        this.f2440t = s0.A(App.c(), R.raw.ls_a2b_command_table, 16);
        this.f1889e = 1;
        this.f2427g = nVar;
    }

    @Override // f0.a
    public void a() {
        Log.e("A2bHiFi", "A2bHiFi deInit() !!");
        this.f2432l = false;
        this.f2433m = false;
        this.f2430j = false;
        this.f2434n = -1;
        this.f2431k = false;
    }

    @Override // f0.a
    public boolean c(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return false;
    }

    @Override // f0.a
    public boolean d() {
        ToolsJni.cmd_251_Normal_Io_Set(12, 1);
        return true;
    }

    @Override // f0.a
    public void e() {
        if (!this.f2430j) {
            Log.e("A2bHiFi", "A2bHiFi loop() !isA2bDiscovered scanCount : " + this.f2439s);
            int i2 = this.f2439s;
            if (i2 % 10 != 0) {
                this.f2439s = (i2 + 1) % 10;
                return;
            }
            this.f2439s = (i2 + 1) % 10;
            boolean z2 = j() == 1;
            this.f2430j = z2;
            if (!z2) {
                return;
            }
            this.f2439s = 0;
            this.f2437q.b(1);
        }
        if (!q()) {
            this.f2437q.g(0);
            int iD = this.f2437q.d();
            Log.e("A2bHiFi", "A2bHiFi loop() marker : " + this.f2437q);
            if (this.f2437q.e() && iD == 0) {
                if (this.f2436p.indexOfKey(0) >= 0) {
                    this.f2436p.get(0).a();
                }
                a();
            }
            if (!this.f2430j) {
                return;
            }
        }
        u(70, 0);
        Log.e("A2bHiFi", "A2bHiFi loop() isSetChipId : " + this.f2431k);
        if (this.f2431k) {
            int iM = m(0);
            boolean z3 = (iM & 1) == 1;
            boolean z4 = ((iM >> 1) & 1) == 1;
            if (!z3 || !z4) {
                Log.e("A2bHiFi", "A2bHiFi loop() a2bRequestEvent : ");
                k(1, 0);
                return;
            }
            int i3 = (iM >> 2) & 1;
            int i4 = (iM >> 3) & 1;
            int i5 = (iM >> 4) & 1;
            Log.e("A2bHiFi", String.format("A2bHiFi loop() status : %02X", Integer.valueOf(iM)));
            boolean z5 = this.f2434n == -1 || i5 == 0;
            if (this.f2435o == 1 && i5 == 1) {
                z5 = (this.f2432l && this.f2433m) ? false : true;
            }
            Log.e("A2bHiFi", "A2bHiFi loop() isReady : " + this.f2434n + " needInit : " + z5 + " isAmp1Init : " + this.f2432l + " isAmp2Init : " + this.f2433m);
            if (z5) {
                int i6 = this.f2435o;
                if (i6 == 0) {
                    l(1, 1, 0);
                } else if (i6 == 1) {
                    l(0, 0, 0);
                    if (!this.f2432l) {
                        this.f2432l = p(0, 1, i3) == 1;
                    }
                    if (!this.f2433m) {
                        this.f2433m = p(0, 2, i4) == 1;
                    }
                }
                Log.e("A2bHiFi", "A2bHiFi Amp Init isReady : " + this.f2434n + " needInit : " + z5 + " isAmp1Init : " + this.f2432l + " isAmp2Init : " + this.f2433m);
            }
            if (this.f2434n != 1 && i5 == 1) {
                n(0);
            }
            this.f2434n = i5;
        }
    }

    @Override // f0.a
    public void f(boolean z2) {
        if (this.f2428h != z2) {
            this.f2428h = z2;
            v(z2 ? 255 : 0, 0);
        }
    }

    @Override // f0.a
    public void g() {
    }

    @Override // f0.a
    public boolean h(y.b bVar, int i2) {
        if (i2 != 10) {
            return false;
        }
        x xVarL2 = this.f2429i.L2();
        if (xVarL2 != null && this.f2436p.size() > 0) {
            for (int i3 = 0; i3 < this.f2436p.size(); i3++) {
                int iKeyAt = this.f2436p.keyAt(i3);
                a aVarValueAt = this.f2436p.valueAt(i3);
                xVarL2.H(bVar, i2, new int[]{iKeyAt}, null, new String[]{aVarValueAt.f2443b, aVarValueAt.f2444c, aVarValueAt.f2445d});
            }
        }
        return true;
    }

    public int j() {
        int[] iArr = this.f2440t;
        if (iArr == null || iArr.length <= 5) {
            return -1;
        }
        int length = iArr.length / 5;
        int i2 = 0;
        int iO = -1;
        while (i2 < length) {
            int i3 = i2 * 5;
            i2++;
            int[] iArrCopyOfRange = Arrays.copyOfRange(this.f2440t, i3, i2 * 5);
            for (int i4 = 3; i4 > 0; i4--) {
                iO = o(iArrCopyOfRange);
                if (iO != -1) {
                    break;
                }
                s0.C(50L);
            }
            if (iO == -1) {
                Log.e("A2bHiFi", "Error!! handle Command Line : " + Arrays.toString(s0.s(iArrCopyOfRange)));
                break;
            }
        }
        return iO;
    }

    public void k(int i2, int i3) {
        r(0, 1, 0);
        w(107, 3, i2);
    }

    public void l(int i2, int i3, int i4) {
        r(0, 1, i4);
        w(107, 5, i2 | (i3 << 4));
    }

    public int m(int i2) {
        r(0, 1, i2);
        return s(107, 4);
    }

    public void n(int i2) {
        r(0, 1, i2);
        if (this.f2436p.get(i2) == null) {
            this.f2436p.put(i2, new a(i2));
        }
        a aVar = this.f2436p.get(i2);
        int iS = s(107, 26);
        int[] iArrT = iS > 0 ? t(107, iS, 27) : null;
        if (iArrT != null) {
            String str = new String(s0.r(iArrT));
            aVar.f2443b = str;
            Log.e("A2bHiFi", String.format("Hard Ver:%s", str));
        }
        int iS2 = s(107, 28);
        if (iS2 > 0) {
            iArrT = t(107, iS2, 29);
        }
        if (iArrT != null) {
            String str2 = new String(s0.r(iArrT));
            aVar.f2444c = str2;
            Log.e("A2bHiFi", String.format("Soft Ver:%s", str2));
        }
        int iS3 = s(107, 30);
        if (iS3 > 0) {
            iArrT = t(107, iS3, 31);
        }
        if (iArrT != null) {
            String str3 = new String(s0.r(iArrT));
            aVar.f2445d = str3;
            Log.e("A2bHiFi", String.format("Time:%s", str3));
        }
        if (s0.t(aVar.f2443b) || s0.t(aVar.f2444c) || s0.t(aVar.f2445d)) {
            return;
        }
        this.f2429i.H0(10, new int[]{i2}, null, new String[]{aVar.f2443b, aVar.f2444c, aVar.f2445d});
    }

    public int o(int[] iArr) {
        if (iArr == null || iArr.length < 5) {
            return -2;
        }
        Log.e("A2bHiFi", "handleCommandLine array : " + Arrays.toString(s0.s(iArr)));
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[4];
        if (i3 == 87) {
            int iX = x(i2, i4, i5);
            Log.e("A2bHiFi", "handleCommandLine write result : " + iX);
            return iX;
        }
        if (i3 == 82) {
            int iS = s(i2, i4);
            Log.e("A2bHiFi", String.format("handleCommandLine read reg: %02X result: %02X", Integer.valueOf(i4), Integer.valueOf(iS)));
            if (iS >= 0 && ((i4 != 2 || iS == 173 || iS == 44) && (i4 != 3 || iS == 40 || iS == 130))) {
                return 1;
            }
        } else if (i3 == 68) {
            s0.C(i5);
            Log.e("A2bHiFi", "handleCommandLine delay result : 1");
            return 1;
        }
        return -1;
    }

    public int p(int i2, int i3, int i4) {
        r(0, 1, i2);
        int[][] iArr = i4 == 1 ? g0.a.f2426i : g0.a.f2425h;
        int i5 = i3 == 2 ? 64 : 32;
        int i6 = -1;
        for (int[] iArr2 : iArr) {
            int i7 = 3;
            while (true) {
                int i8 = i7 - 1;
                if (i7 <= 0) {
                    break;
                }
                if (w(107, iArr2[0] | i5, iArr2[1]) > 0) {
                    s0.C(30L);
                    i6 = 1;
                    break;
                }
                s0.C(30L);
                i6 = -1;
                i7 = i8;
            }
            Log.e("A2bHiFi", "initAmp write: " + Arrays.toString(s0.s(iArr2)) + " ampIndex: " + i3 + " ret: " + i6);
            if (i6 != 1) {
                break;
            }
        }
        return i6;
    }

    public boolean q() {
        r(0, 0, 0);
        int iS = s(107, 2);
        return iS == 173 || iS == 44;
    }

    public void r(int i2, int i3, int i4) {
        if (i4 >= 10) {
            Log.e("A2bHiFi", "ls_adb_slave_select nodeNumber: " + i4);
            return;
        }
        int i5 = i2 == 1 ? 128 : 0;
        if (i3 == 1) {
            i5 |= 32;
        }
        w(106, 1, i5 | i4);
    }

    public final int s(int i2, int i3) {
        int iG;
        synchronized (this.f2441u) {
            iG = this.f2427g.g(i2, i3);
        }
        return iG;
    }

    public final int[] t(int i2, int i3, int... iArr) {
        int[] iArrE;
        synchronized (this.f2441u) {
            iArrE = this.f2427g.e(i3, i2, false, iArr);
        }
        return iArrE;
    }

    public void u(int i2, int i3) {
        if (this.f2431k) {
            return;
        }
        r(0, 0, i3);
        this.f2431k = x(107, 0, i2) == 1;
    }

    public void v(int i2, int i3) {
        r(0, 1, i3);
        w(107, 1, i2);
    }

    public final int w(int i2, int i3, int... iArr) {
        int iD;
        synchronized (this.f2441u) {
            iD = this.f2427g.d(i2, new int[]{i3}, iArr);
        }
        return iD;
    }

    public final int x(int i2, int i3, int i4) {
        int i5;
        synchronized (this.f2441u) {
            int i6 = 3;
            do {
                int iH = this.f2427g.h(i2, i3, i4);
                StringBuilder sb = new StringBuilder();
                sb.append("writeWithCheckResult write ret : ");
                sb.append(iH);
                int i7 = 1;
                sb.append(String.format(" %02X %02X", Integer.valueOf(i3), Integer.valueOf(i4)));
                Log.e("A2bHiFi", sb.toString());
                i5 = iH >= 0 ? 1 : -1;
                if (i5 > 0 && i2 == 107) {
                    s0.C(10L);
                    int iG = this.f2427g.g(i2, i3);
                    Log.e("A2bHiFi", "writeWithCheckResult read: " + String.format("%02X %02X ret: %02X", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(iG)));
                    if (iG != i4) {
                        i7 = -1;
                    }
                    i5 = i7;
                }
                i6--;
                if (i5 >= 0) {
                    break;
                }
            } while (i6 > 0);
        }
        return i5;
    }
}
