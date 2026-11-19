package a1;

import android.bluetooth.BluetoothClass;
import android.net.ProxyProperties;
import android.util.Log;
import android.util.SparseIntArray;
import app.App;
import c.f;
import e.g;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Properties;
import o1.h0;
import o1.j;
import o1.s0;
import org.json.JSONObject;
import z.k;

/* JADX INFO: loaded from: classes2.dex */
public class a implements d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SparseIntArray f102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SparseIntArray f103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public SparseIntArray f104n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SparseIntArray f105o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public SparseIntArray f106p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public SparseIntArray f107q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public SparseIntArray f108r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public SparseIntArray f109s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f91a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f92b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f93c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f94d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f95e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f96f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f97g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f98h = "Panel_keys";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f99i = "Bsp_keys";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f100j = "Panel_keys_mcu";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f101k = "steer_config.properties";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f110t = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public SparseIntArray f112v = new SparseIntArray();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int[] f113w = {518, 530, 6, 577, 572, 545, 556, 0, 576, 5, 621, 0, 1049, BluetoothClass.Device.AUDIO_VIDEO_HEADPHONES, 0, 0, 1050, 0, 0, 0};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public h0 f111u = new h0("Steer");

    /* JADX INFO: renamed from: a1.a$a, reason: collision with other inner class name */
    public class RunnableC0001a implements Runnable {
        public RunnableC0001a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            a.this.u("/sdcard/steer_config.properties");
            a.this.I();
        }
    }

    public final void A() {
        this.f108r = this.f109s.m17clone();
        if (b.f125k) {
            Log.e("Steer", "----->>>  saveMcuKeyData : " + this.f108r + " shareUtils: " + this.f111u);
        }
        this.f111u.s(2, this.f108r);
        this.f111u.e(2);
    }

    public final void B() {
        this.f104n = this.f105o.m17clone();
        this.f102l = this.f103m.m17clone();
        this.f106p = this.f107q.m17clone();
        this.f111u.s(0, this.f104n);
        this.f111u.s(1, this.f102l);
        this.f111u.s(3, this.f106p);
        this.f111u.e(0);
        this.f111u.e(1);
        this.f111u.e(3);
        if (b.f125k) {
            Log.e("Steer", "save learnedFuncs : " + this.f104n);
            Log.e("Steer", "save defFuncs : " + this.f102l);
            Log.e("Steer", "save longClickFuncs : " + this.f106p);
        }
    }

    public final void C() {
        this.f111u.s(5, this.f112v);
        this.f111u.e(5);
    }

    public void D(int i2, int i3) {
        int i4;
        this.f105o.put(i2, i3);
        int i5 = b.f119e;
        if (i5 == -1 || i5 == 50 || (i4 = i2 - 60) < 0) {
            return;
        }
        k.s(50, i4, 0);
        this.f107q.delete(i2);
        c.l(11, i2, 0);
    }

    public boolean E(int i2, int i3) {
        switch (i2) {
            case 0:
                k.s(1, 17, i3);
                break;
            case 1:
                k.s(1, 18, i3);
                break;
            case 2:
                k.s(1, 19, i3);
                break;
            case 3:
                k.s(1, 20, i3);
                break;
            case 4:
                k.s(1, 21, i3);
                break;
            case 5:
                k.s(1, 23, i3);
                break;
            case 6:
                k.s(1, 22, i3);
                break;
            case 7:
                k.s(1, 24, i3);
                break;
            case 8:
                k.s(1, 25, i3);
                break;
            case 9:
                k.s(1, 26, i3);
                break;
            case 10:
                k.s(1, 27, i3);
                break;
            case 11:
                k.s(1, 28, i3);
                break;
            case 12:
                k.s(1, 29, i3);
                break;
            case 13:
            case 14:
            case 15:
            default:
                return false;
            case 16:
                k.s(1, 128, i3);
                break;
            case 17:
                k.s(1, 129, i3);
                break;
            case 18:
                k.s(1, 130, i3);
                break;
            case 19:
                k.s(1, 131, i3);
                break;
            case 20:
                k.s(1, 132, i3);
                break;
            case 21:
                k.s(1, 133, i3);
                break;
            case 22:
                k.s(1, 134, i3);
                break;
            case 23:
                k.s(1, 135, i3);
                break;
            case 24:
                k.s(1, 136, i3);
                break;
            case 25:
                k.s(1, 137, i3);
                break;
            case 26:
                k.s(1, 138, i3);
                break;
        }
        return true;
    }

    public void F(int i2, int i3) {
        this.f109s.put(i2, i3);
    }

    public SparseIntArray G() {
        return this.f112v.m17clone();
    }

    public void H(int i2) {
        int i3 = this.f102l.get(i2, -1);
        if (b.f125k) {
            Log.e("Steer", "   ====>>  steerEvent : " + i2 + " func : " + i3);
        }
        if (i3 >= 0) {
            f.e().c(i3);
        }
    }

    public void I() {
        if (s0.t(this.f110t)) {
            return;
        }
        String strTrim = this.f110t.replace(" ", ProxyProperties.LOCAL_EXCL_LIST).trim();
        if (s0.t(strTrim)) {
            return;
        }
        int i2 = 1;
        String[] strArrSplit = strTrim.substring(1, strTrim.length() - 1).split(",");
        int[] iArr = new int[strArrSplit.length + 1];
        iArr[0] = 198;
        for (String str : strArrSplit) {
            int i3 = i2 + 1;
            try {
                iArr[i2] = Integer.parseInt(str, 16);
                i2 = i3;
            } catch (Exception unused) {
                i2 = i3 + 1;
                iArr[i3] = 255;
            }
        }
        k.s(iArr);
        this.f110t = null;
    }

    public final String J() {
        return a.f.B() + "/oem/steer_config.properties";
    }

    @Override // a1.d
    public void a() throws Throwable {
        s();
    }

    @Override // a1.d
    public void b() {
    }

    @Override // a1.d
    public void c(int i2, int i3) {
        if (b.f119e == 50) {
            return;
        }
        c.g(-1);
        if (i2 < 0 || i2 >= 50) {
            return;
        }
        if (b.f125k) {
            Log.e("Steer", "keyAdc keyCode : " + i2 + "  adc : " + i3);
        }
        E(i2, i3);
    }

    @Override // a1.d
    public void clear() {
        k.s(1, 16, 32);
        n();
    }

    @Override // a1.d
    public int d(int i2, int i3) {
        return this.f109s.get(i2, i3);
    }

    @Override // a1.d
    public void e(int i2, int i3, int i4) {
        if (b.f119e == 50) {
            return;
        }
        c.g(-1);
        if (i2 < 16 || i2 >= 50 || !E(i2, i4)) {
            return;
        }
        if (b.f125k) {
            Log.e("Steer", "11 keyAdc keyCode : " + i2 + "  adc : " + i4 + " func : " + i3);
        }
        this.f103m.put(i2, i3);
    }

    @Override // a1.d
    public void f(int i2) {
        if (i2 == 1) {
            if (b.f125k) {
                a.f.p().s("开始学习");
                Log.d("Steer", "---> to mcu start study C1 01");
            }
            k.s(193, 1);
            return;
        }
        if (i2 == 2) {
            if (b.f125k) {
                a.f.p().s("结束学习并保存 ");
                Log.d("Steer", "---->to mcu end study C1 02");
            }
            k.s(193, 2);
            A();
            b.f123i = 0;
            b.f124j = 0;
            return;
        }
        if (i2 == 3) {
            if (b.f125k) {
                a.f.p().s("清除所有学习的按键 ");
                Log.d("Steer", "-----> to mcu clear allKey C1 03");
            }
            n();
            k.s(193, 3);
            return;
        }
        if (i2 != 4) {
            return;
        }
        if (b.f125k) {
            a.f.p().s("查询已经学习的按键 ");
            Log.d("Steer", "----> to mcu search allKey C1 04");
        }
        k.s(193, 4);
    }

    @Override // a1.d
    public void g(int i2, int i3) {
        if (i2 == -1 && i3 == -1) {
            this.f112v = new SparseIntArray();
            C();
            c.l(13, i2, i3);
        } else {
            if (i2 < 0 || i2 >= 20 || i3 < 0) {
                return;
            }
            if (i3 == 0) {
                this.f112v.delete(i2);
            } else {
                this.f112v.put(i2, i3);
            }
            C();
            c.l(13, i2, i3);
        }
    }

    @Override // a1.d
    public void h(int i2, int i3) {
        if ((i2 < 0 || i2 > 24) && (i2 < 35 || i2 >= 55)) {
            return;
        }
        b.f123i = i2;
        b.f124j = i3;
        k.s(194, i2);
        if (b.f125k) {
            Log.d("Steer", "---> study key keycode = " + i2 + " func = " + i3 + " to mcu 0xC2 " + i2);
        }
        this.f109s.put(i2, i3);
    }

    @Override // a1.d
    public void i(int i2, int i3, int i4) {
        int i5;
        if (this.f103m.indexOfKey(i2) >= 0 && (i5 = i2 - 60) >= 0) {
            k.s(50, i5, i4);
            if (b.f125k) {
                Log.e("Steer", "onLongClickfunc keyCode : " + i2 + " func : " + i3);
            }
            this.f107q.put(i2, i3);
            c.l(11, i2, i3);
        }
    }

    @Override // a1.d
    public void j(int i2, int i3) {
        if (b.f119e == 50) {
            return;
        }
        c.g(-1);
        int i4 = i2 - 60;
        if (i4 >= 0) {
            k.s(53, i4);
            if (b.f125k) {
                Log.e("Steer", "onClickfunc keyCode : " + i2 + " func : " + i3);
            }
            this.f103m.put(i2, i3);
            c.l(10, i2, i3);
        }
    }

    @Override // a1.d
    public void k(int i2, int i3) {
        int iQ = q(i2);
        if (b.f125k) {
            Log.d("Steer", "execReserveKey index=" + i2 + " func=" + iQ + " action=" + i3);
        }
        if (iQ != 0) {
            f.e().d(iQ, i3);
        } else {
            g.F(i2, i3);
        }
    }

    @Override // a1.d
    public void l(int i2) {
        if (i2 == 0) {
            c.e(0);
            k.s(1, 16, 0);
            return;
        }
        if (i2 == 1) {
            c.e(1);
            k.s(1, 16, 1);
            k.s(1, 16, 2);
        } else {
            if (i2 != 2) {
                return;
            }
            if (b.f121g == 0) {
                l(1);
            } else {
                l(0);
            }
        }
    }

    public final void n() {
        this.f105o.clear();
        this.f104n.clear();
        this.f102l.clear();
        this.f103m.clear();
        this.f106p.clear();
        this.f107q.clear();
        this.f111u.v(0);
        this.f111u.v(1);
        this.f111u.v(3);
        c.l(11, new int[0]);
        c.l(10, new int[0]);
    }

    public void o() {
        this.f109s.clear();
        this.f108r.clear();
        this.f111u.v(2);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void p(byte[] bArr) {
        FileOutputStream fileOutputStream;
        Throwable th;
        Exception e2;
        if (bArr == null) {
            return;
        }
        Properties properties = new Properties();
        SparseIntArray sparseIntArrayM17clone = this.f108r.m17clone();
        HashMap map = new HashMap();
        int size = sparseIntArrayM17clone.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            map.put(sparseIntArrayM17clone.keyAt(i3) + ProxyProperties.LOCAL_EXCL_LIST, Integer.valueOf(sparseIntArrayM17clone.valueAt(i3)));
        }
        properties.put("Panel_keys", new JSONObject(map).toString());
        HashMap map2 = new HashMap();
        while (true) {
            int[] iArr = this.f113w;
            if (i2 < iArr.length) {
                if (iArr[i2] != 0) {
                    map2.put(i2 + ProxyProperties.LOCAL_EXCL_LIST, Integer.valueOf(this.f113w[i2]));
                }
                i2++;
            } else {
                properties.put("Bsp_keys", new JSONObject(map2).toString());
                properties.put("Panel_keys_mcu", Arrays.toString(s0.d(bArr)));
                try {
                    fileOutputStream = new FileOutputStream("/sdcard/steer_config.properties");
                    try {
                        try {
                            properties.store(fileOutputStream, App.c().getPackageName());
                            try {
                                fileOutputStream.close();
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            throw new RuntimeException(e2);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    fileOutputStream = null;
                    e2 = e4;
                } catch (Throwable th3) {
                    fileOutputStream = null;
                    th = th3;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            }
        }
    }

    public int q(int i2) {
        if (i2 < 0 || i2 >= 20) {
            return 0;
        }
        return this.f112v.get(i2, this.f113w[i2]);
    }

    public void r() {
        j.c(new RunnableC0001a(), 50L);
    }

    public final void s() throws Throwable {
        v();
        w();
        x();
        if (this.f111u.h(6, 0) == 0) {
            t(J());
        }
    }

    @Override // a1.d
    public void save() {
        k.s(1, 16, 33);
        B();
    }

    public final void t(String str) throws Throwable {
        if (!new File(str).exists()) {
            return;
        }
        Properties properties = new Properties();
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader(str);
            try {
                properties.load(fileReader2);
                try {
                    fileReader2.close();
                } catch (IOException unused) {
                }
                if (z(properties.getProperty("Bsp_keys", null))) {
                    this.f111u.q(6, 1);
                    this.f111u.e(6);
                }
            } catch (Exception unused2) {
                fileReader = fileReader2;
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (IOException unused3) {
                    }
                }
            } catch (Throwable th) {
                th = th;
                fileReader = fileReader2;
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0089 A[PHI: r10
      0x0089: PHI (r10v5 boolean) = (r10v4 boolean), (r10v9 boolean), (r10v9 boolean) binds: [B:21:0x0031, B:32:0x006e, B:35:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean u(String str) throws Throwable {
        FileReader fileReader;
        boolean z2;
        boolean z3 = false;
        if (!new File(str).exists()) {
            return false;
        }
        Properties properties = new Properties();
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(str);
            try {
                properties.load(fileReader);
                z2 = true;
                try {
                    fileReader.close();
                } catch (IOException unused) {
                }
            } catch (Exception unused2) {
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (IOException unused3) {
                    }
                }
                z2 = false;
            } catch (Throwable th) {
                th = th;
                fileReader2 = fileReader;
                if (fileReader2 != null) {
                    try {
                        fileReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (z2) {
            String property = properties.getProperty("Panel_keys", null);
            SparseIntArray sparseIntArray = new SparseIntArray();
            try {
                JSONObject jSONObject = new JSONObject(property);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!s0.j(next, "des")) {
                        sparseIntArray.put(Integer.parseInt(next, 10), jSONObject.getInt(next));
                    }
                }
            } catch (Exception unused6) {
                sparseIntArray.clear();
                z2 = false;
            }
            if (z2) {
                z(properties.getProperty("Bsp_keys", null));
                String property2 = properties.getProperty("Panel_keys_mcu", null);
                if (!s0.t(property2)) {
                    this.f108r = sparseIntArray;
                    this.f110t = property2;
                    z3 = z2;
                }
            } else {
                z3 = z2;
            }
        } else {
            z3 = z2;
        }
        this.f109s = this.f108r.m17clone();
        A();
        return z3;
    }

    public final void v() {
        SparseIntArray sparseIntArrayK = this.f111u.k(2);
        this.f108r = sparseIntArrayK;
        if ((sparseIntArrayK == null || sparseIntArrayK.size() == 0) && this.f111u.h(4, 0) == 0 && u(J())) {
            this.f111u.q(4, 1);
            this.f111u.e(4);
        }
        this.f109s = this.f108r.m17clone();
        if (b.f125k) {
            Log.e("Steer", "load panelKeyFucs : " + this.f108r);
            Log.e("Steer", "load learningKeyFuncs : " + this.f109s);
        }
    }

    public final void w() {
        SparseIntArray sparseIntArrayK = this.f111u.k(0);
        this.f104n = sparseIntArrayK;
        this.f105o = sparseIntArrayK.m17clone();
        SparseIntArray sparseIntArrayK2 = this.f111u.k(1);
        this.f102l = sparseIntArrayK2;
        this.f103m = sparseIntArrayK2.m17clone();
        SparseIntArray sparseIntArrayK3 = this.f111u.k(3);
        this.f106p = sparseIntArrayK3;
        this.f107q = sparseIntArrayK3.m17clone();
        if (b.f125k) {
            Log.e("Steer", "load learnedFuncs : " + this.f104n);
            Log.e("Steer", "load defFuncs : " + this.f102l);
            Log.e("Steer", "load longClickFuncs : " + this.f106p);
        }
    }

    public final void x() {
        SparseIntArray sparseIntArrayK = this.f111u.k(5);
        this.f112v = sparseIntArrayK;
        if (sparseIntArrayK == null) {
            this.f112v = new SparseIntArray();
        }
        if (b.f125k) {
            Log.e("Steer", "load reserveKeyFuncs : " + this.f112v);
        }
    }

    public void y(int i2) {
        int i3 = this.f106p.get(i2, -1);
        if (b.f125k) {
            Log.e("Steer", "   ====>>  onLongClick : " + i2 + " func : " + i3);
        }
        if (i3 >= 0) {
            f.e().c(i3);
        }
    }

    public final boolean z(String str) {
        int i2;
        if (s0.t(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!s0.j(next, "des") && (i2 = Integer.parseInt(next, 10)) >= 0 && i2 < 20) {
                    this.f113w[i2] = jSONObject.getInt(next);
                }
            }
            if (!b.f125k) {
                return true;
            }
            Log.e("Steer", "parseBspKeyConfig : " + str);
            return true;
        } catch (Exception unused) {
            Log.e("Steer", "parseBspKeyConfig error : " + str);
            return false;
        }
    }
}
