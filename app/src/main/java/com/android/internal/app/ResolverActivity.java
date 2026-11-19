package com.android.internal.app;

import android.R;
import android.app.ActivityManager;
import android.app.ActivityManagerNative;
import android.app.AppGlobals;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.IPackageManager;
import android.content.pm.LabeledIntent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.PatternMatcher;
import android.os.RemoteException;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.android.internal.content.PackageMonitor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ResolverActivity extends AlertActivity implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PackageManager f960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ListView f963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Button f964i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Button f965j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f966k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f967l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f968m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f970o;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f969n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final PackageMonitor f971p = new a();

    public class a extends PackageMonitor {
        public a() {
        }

        @Override // com.android.internal.content.PackageMonitor
        public void onSomePackagesChanged() {
            ResolverActivity.this.f959d.c();
        }
    }

    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ResolveInfo f973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CharSequence f974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Drawable f975c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f976d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Intent f977e;

        public b(ResolveInfo resolveInfo, CharSequence charSequence, CharSequence charSequence2, Intent intent) {
            this.f973a = resolveInfo;
            this.f974b = charSequence;
            this.f976d = charSequence2;
            this.f977e = intent;
        }
    }

    public class c implements AdapterView.OnItemLongClickListener {
        public c() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            ResolverActivity.this.m(ResolverActivity.this.f959d.f(i2));
            return true;
        }
    }

    public class d extends AsyncTask<b, Void, b> {
        public d() {
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b doInBackground(b... bVarArr) {
            b bVar = bVarArr[0];
            if (bVar.f975c == null) {
                bVar.f975c = ResolverActivity.this.i(bVar.f973a);
            }
            return bVar;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(b bVar) {
            ResolverActivity.this.f959d.notifyDataSetChanged();
        }
    }

    public final class e extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent[] f981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<ResolveInfo> f982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ResolveInfo f983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Intent f984d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f985e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final LayoutInflater f986f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<ResolveInfo> f988h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f989i = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<b> f987g = new ArrayList();

        public e(Context context, Intent intent, Intent[] intentArr, List<ResolveInfo> list, int i2) {
            this.f984d = new Intent(intent);
            this.f981a = intentArr;
            this.f982b = list;
            this.f985e = i2;
            this.f986f = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            e();
        }

        public final void a(View view, b bVar) {
            f fVar = (f) view.getTag();
            fVar.f991a.setText(bVar.f974b);
            if (ResolverActivity.this.f962g) {
                fVar.f992b.setVisibility(0);
                fVar.f992b.setText(bVar.f976d);
            } else {
                fVar.f992b.setVisibility(8);
            }
            if (bVar.f975c == null) {
                ResolverActivity.this.new d().execute(bVar);
            }
            fVar.f993c.setImageDrawable(bVar.f975c);
        }

        public int b() {
            return this.f989i;
        }

        public void c() {
            getCount();
            e();
            notifyDataSetChanged();
            if (getCount() == 0) {
                ResolverActivity.this.finish();
            }
        }

        public final void d(List<ResolveInfo> list, int i2, int i3, ResolveInfo resolveInfo, CharSequence charSequence) {
            boolean z2 = true;
            if ((i3 - i2) + 1 == 1) {
                ResolveInfo resolveInfo2 = this.f983c;
                if (resolveInfo2 != null && resolveInfo2.activityInfo.packageName.equals(resolveInfo.activityInfo.packageName) && this.f983c.activityInfo.name.equals(resolveInfo.activityInfo.name)) {
                    this.f989i = this.f987g.size();
                }
                this.f987g.add(ResolverActivity.this.new b(resolveInfo, charSequence, null, null));
                return;
            }
            ResolverActivity.this.f962g = true;
            CharSequence charSequenceLoadLabel = resolveInfo.activityInfo.applicationInfo.loadLabel(ResolverActivity.this.f960e);
            boolean z3 = charSequenceLoadLabel == null;
            if (!z3) {
                HashSet hashSet = new HashSet();
                hashSet.add(charSequenceLoadLabel);
                int i4 = i2 + 1;
                while (true) {
                    if (i4 > i3) {
                        z2 = z3;
                        break;
                    }
                    CharSequence charSequenceLoadLabel2 = list.get(i4).activityInfo.applicationInfo.loadLabel(ResolverActivity.this.f960e);
                    if (charSequenceLoadLabel2 == null || hashSet.contains(charSequenceLoadLabel2)) {
                        break;
                    }
                    hashSet.add(charSequenceLoadLabel2);
                    i4++;
                }
                hashSet.clear();
                z3 = z2;
            }
            while (i2 <= i3) {
                ResolveInfo resolveInfo3 = list.get(i2);
                ResolveInfo resolveInfo4 = this.f983c;
                if (resolveInfo4 != null && resolveInfo4.activityInfo.packageName.equals(resolveInfo3.activityInfo.packageName) && this.f983c.activityInfo.name.equals(resolveInfo3.activityInfo.name)) {
                    this.f989i = this.f987g.size();
                }
                if (z3) {
                    this.f987g.add(ResolverActivity.this.new b(resolveInfo3, charSequence, resolveInfo3.activityInfo.packageName, null));
                } else {
                    List<b> list2 = this.f987g;
                    ResolverActivity resolverActivity = ResolverActivity.this;
                    list2.add(resolverActivity.new b(resolveInfo3, charSequence, resolveInfo3.activityInfo.applicationInfo.loadLabel(resolverActivity.f960e), null));
                }
                i2++;
            }
        }

        public final void e() {
            int size;
            try {
                IPackageManager packageManager = AppGlobals.getPackageManager();
                Intent intent = this.f984d;
                this.f983c = packageManager.getLastChosenActivity(intent, intent.resolveTypeIfNeeded(ResolverActivity.this.getContentResolver()), 65536);
            } catch (RemoteException e2) {
                Log.d("ResolverActivity", "Error calling setLastChosenActivity\n" + e2);
            }
            this.f987g.clear();
            List<ResolveInfo> listQueryIntentActivities = this.f982b;
            if (listQueryIntentActivities != null) {
                this.f988h = null;
            } else {
                listQueryIntentActivities = ResolverActivity.this.f960e.queryIntentActivities(this.f984d, 65536 | (ResolverActivity.this.f961f ? 64 : 0));
                this.f988h = listQueryIntentActivities;
                if (listQueryIntentActivities != null) {
                    for (int size2 = listQueryIntentActivities.size() - 1; size2 >= 0; size2--) {
                        ActivityInfo activityInfo = listQueryIntentActivities.get(size2).activityInfo;
                        if (ActivityManager.checkComponentPermission(activityInfo.permission, this.f985e, activityInfo.applicationInfo.uid, activityInfo.exported) != 0) {
                            if (this.f988h == listQueryIntentActivities) {
                                this.f988h = new ArrayList(this.f988h);
                            }
                            listQueryIntentActivities.remove(size2);
                        }
                    }
                }
            }
            if (listQueryIntentActivities == null || (size = listQueryIntentActivities.size()) <= 0) {
                return;
            }
            ResolveInfo resolveInfo = listQueryIntentActivities.get(0);
            for (int i2 = 1; i2 < size; i2++) {
                ResolveInfo resolveInfo2 = listQueryIntentActivities.get(i2);
                if (resolveInfo.priority != resolveInfo2.priority || resolveInfo.isDefault != resolveInfo2.isDefault) {
                    while (i2 < size) {
                        if (this.f988h == listQueryIntentActivities) {
                            this.f988h = new ArrayList(this.f988h);
                        }
                        listQueryIntentActivities.remove(i2);
                        size--;
                    }
                }
            }
            if (size > 1) {
                Collections.sort(listQueryIntentActivities, new ResolveInfo.DisplayNameComparator(ResolverActivity.this.f960e));
            }
            if (this.f981a != null) {
                int i3 = 0;
                while (true) {
                    Intent[] intentArr = this.f981a;
                    if (i3 >= intentArr.length) {
                        break;
                    }
                    Intent intent2 = intentArr[i3];
                    if (intent2 != null) {
                        ActivityInfo activityInfoResolveActivityInfo = intent2.resolveActivityInfo(ResolverActivity.this.getPackageManager(), 0);
                        if (activityInfoResolveActivityInfo == null) {
                            Log.w("ResolverActivity", "No activity found for " + intent2);
                        } else {
                            ResolveInfo resolveInfo3 = new ResolveInfo();
                            resolveInfo3.activityInfo = activityInfoResolveActivityInfo;
                            if (intent2 instanceof LabeledIntent) {
                                LabeledIntent labeledIntent = (LabeledIntent) intent2;
                                resolveInfo3.resolvePackageName = labeledIntent.getSourcePackage();
                                resolveInfo3.labelRes = labeledIntent.getLabelResource();
                                resolveInfo3.nonLocalizedLabel = labeledIntent.getNonLocalizedLabel();
                                resolveInfo3.icon = labeledIntent.getIconResource();
                            }
                            List<b> list = this.f987g;
                            ResolverActivity resolverActivity = ResolverActivity.this;
                            list.add(resolverActivity.new b(resolveInfo3, resolveInfo3.loadLabel(resolverActivity.getPackageManager()), null, intent2));
                        }
                    }
                    i3++;
                }
            }
            ResolveInfo resolveInfo4 = listQueryIntentActivities.get(0);
            CharSequence charSequenceLoadLabel = resolveInfo4.loadLabel(ResolverActivity.this.f960e);
            ResolverActivity.this.f962g = false;
            ResolveInfo resolveInfo5 = resolveInfo4;
            int i4 = 0;
            CharSequence charSequence = charSequenceLoadLabel;
            for (int i5 = 1; i5 < size; i5++) {
                if (charSequence == null) {
                    charSequence = resolveInfo5.activityInfo.packageName;
                }
                ResolveInfo resolveInfo6 = listQueryIntentActivities.get(i5);
                CharSequence charSequenceLoadLabel2 = resolveInfo6.loadLabel(ResolverActivity.this.f960e);
                if (charSequenceLoadLabel2 == null) {
                    charSequenceLoadLabel2 = resolveInfo6.activityInfo.packageName;
                }
                CharSequence charSequence2 = charSequenceLoadLabel2;
                if (!charSequence2.equals(charSequence)) {
                    d(listQueryIntentActivities, i4, i5 - 1, resolveInfo5, charSequence);
                    i4 = i5;
                    resolveInfo5 = resolveInfo6;
                    charSequence = charSequence2;
                }
            }
            d(listQueryIntentActivities, i4, size - 1, resolveInfo5, charSequence);
        }

        public ResolveInfo f(int i2) {
            return this.f987g.get(i2).f973a;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f987g.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i2) {
            return this.f987g.get(i2);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i2) {
            return i2;
        }

        @Override // android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = this.f986f.inflate(17367175, viewGroup, false);
                f fVar = new f(view);
                view.setTag(fVar);
                ViewGroup.LayoutParams layoutParams = fVar.f993c.getLayoutParams();
                int i3 = ResolverActivity.this.f967l;
                layoutParams.height = i3;
                layoutParams.width = i3;
            }
            a(view, this.f987g.get(i2));
            return view;
        }

        public Intent intentForPosition(int i2) {
            b bVar = this.f987g.get(i2);
            Intent intent = bVar.f977e;
            if (intent == null) {
                intent = this.f984d;
            }
            Intent intent2 = new Intent(intent);
            intent2.addFlags(50331648);
            ActivityInfo activityInfo = bVar.f973a.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            return intent2;
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f993c;

        public f(View view) {
            this.f991a = (TextView) view.findViewById(R.id.text1);
            this.f992b = (TextView) view.findViewById(R.id.text2);
            this.f993c = (ImageView) view.findViewById(R.id.icon);
        }
    }

    public Drawable h(Resources resources, int i2) {
        try {
            return resources.getDrawableForDensity(i2, this.f966k);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    public Drawable i(ResolveInfo resolveInfo) {
        Drawable drawableH;
        Drawable drawableH2;
        try {
            String str = resolveInfo.resolvePackageName;
            if (str != null && resolveInfo.icon != 0 && (drawableH2 = h(this.f960e.getResourcesForApplication(str), resolveInfo.icon)) != null) {
                return drawableH2;
            }
            int iconResource = resolveInfo.getIconResource();
            if (iconResource != 0 && (drawableH = h(this.f960e.getResourcesForApplication(resolveInfo.activityInfo.packageName), iconResource)) != null) {
                return drawableH;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("ResolverActivity", "Couldn't find resources for package", e2);
        }
        return resolveInfo.loadIcon(this.f960e);
    }

    public final Intent j() {
        Intent intent = new Intent(getIntent());
        intent.setComponent(null);
        intent.setFlags(intent.getFlags() & (-8388609));
        return intent;
    }

    public void k(Bundle bundle, Intent intent, CharSequence charSequence, Intent[] intentArr, List<ResolveInfo> list, boolean z2) {
        setTheme(16974621);
        super.onCreate(bundle);
        try {
            this.f958c = ActivityManagerNative.getDefault().getLaunchedFromUid(getActivityToken());
        } catch (RemoteException unused) {
            this.f958c = -1;
        }
        this.f960e = getPackageManager();
        this.f961f = z2;
        this.f968m = getResources().getInteger(17694786);
        AlertController.b bVar = this.f786b;
        bVar.f820f = charSequence;
        this.f971p.register(this, getMainLooper(), false);
        this.f970o = true;
        ActivityManager activityManager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        this.f966k = activityManager.getLauncherLargeIconDensity();
        this.f967l = activityManager.getLauncherLargeIconSize();
        e eVar = new e(this, intent, intentArr, list, this.f958c);
        this.f959d = eVar;
        int count = eVar.getCount();
        int i2 = this.f958c;
        if (i2 < 0 || UserHandle.isIsolated(i2)) {
            finish();
            return;
        }
        if (count > 1) {
            View viewInflate = getLayoutInflater().inflate(17367176, (ViewGroup) null);
            bVar.f836v = viewInflate;
            ListView listView = (ListView) viewInflate.findViewById(16909076);
            this.f963h = listView;
            listView.setAdapter((ListAdapter) this.f959d);
            this.f963h.setOnItemClickListener(this);
            this.f963h.setOnItemLongClickListener(new c());
            if (z2) {
                this.f963h.setChoiceMode(1);
            }
        } else {
            if (count == 1) {
                startActivity(this.f959d.intentForPosition(0));
                this.f971p.unregister();
                this.f970o = false;
                finish();
                return;
            }
            bVar.f822h = getResources().getText(17040383);
        }
        a();
        if (z2) {
            ViewGroup viewGroup = (ViewGroup) findViewById(16908945);
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                this.f964i = (Button) viewGroup.findViewById(16909077);
                this.f965j = (Button) viewGroup.findViewById(16909078);
            } else {
                this.f961f = false;
            }
            int iB = this.f959d.b();
            if (iB >= 0) {
                this.f963h.setItemChecked(iB, true);
                onItemClick(null, null, iB, 0L);
            }
        }
    }

    public void l(ResolveInfo resolveInfo, Intent intent, boolean z2) {
        String strResolveType;
        if (this.f961f && this.f959d.f988h != null) {
            IntentFilter intentFilter = new IntentFilter();
            if (intent.getAction() != null) {
                intentFilter.addAction(intent.getAction());
            }
            Set<String> categories = intent.getCategories();
            if (categories != null) {
                Iterator<String> it = categories.iterator();
                while (it.hasNext()) {
                    intentFilter.addCategory(it.next());
                }
            }
            intentFilter.addCategory(Intent.CATEGORY_DEFAULT);
            int i2 = resolveInfo.match & IntentFilter.MATCH_CATEGORY_MASK;
            Uri data = intent.getData();
            if (i2 == 6291456 && (strResolveType = intent.resolveType(this)) != null) {
                try {
                    intentFilter.addDataType(strResolveType);
                } catch (IntentFilter.MalformedMimeTypeException e2) {
                    Log.w("ResolverActivity", e2);
                    intentFilter = null;
                }
            }
            if (data != null && data.getScheme() != null && (i2 != 6291456 || (!ContentResolver.SCHEME_FILE.equals(data.getScheme()) && !"content".equals(data.getScheme())))) {
                intentFilter.addDataScheme(data.getScheme());
                Iterator<PatternMatcher> itSchemeSpecificPartsIterator = resolveInfo.filter.schemeSpecificPartsIterator();
                if (itSchemeSpecificPartsIterator != null) {
                    String schemeSpecificPart = data.getSchemeSpecificPart();
                    while (schemeSpecificPart != null && itSchemeSpecificPartsIterator.hasNext()) {
                        PatternMatcher next = itSchemeSpecificPartsIterator.next();
                        if (next.match(schemeSpecificPart)) {
                            intentFilter.addDataSchemeSpecificPart(next.getPath(), next.getType());
                            break;
                        }
                    }
                }
                Iterator<IntentFilter.AuthorityEntry> itAuthoritiesIterator = resolveInfo.filter.authoritiesIterator();
                if (itAuthoritiesIterator != null) {
                    while (itAuthoritiesIterator.hasNext()) {
                        IntentFilter.AuthorityEntry next2 = itAuthoritiesIterator.next();
                        if (next2.match(data) >= 0) {
                            int port = next2.getPort();
                            intentFilter.addDataAuthority(next2.getHost(), port >= 0 ? Integer.toString(port) : null);
                            break;
                        }
                    }
                }
                Iterator<PatternMatcher> itPathsIterator = resolveInfo.filter.pathsIterator();
                if (itPathsIterator != null) {
                    String path = data.getPath();
                    while (path != null && itPathsIterator.hasNext()) {
                        PatternMatcher next3 = itPathsIterator.next();
                        if (next3.match(path)) {
                            intentFilter.addDataPath(next3.getPath(), next3.getType());
                            break;
                        }
                    }
                }
            }
            if (intentFilter != null) {
                int size = this.f959d.f988h.size();
                ComponentName[] componentNameArr = new ComponentName[size];
                int i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    ResolveInfo resolveInfo2 = this.f959d.f988h.get(i4);
                    ActivityInfo activityInfo = resolveInfo2.activityInfo;
                    componentNameArr[i4] = new ComponentName(activityInfo.packageName, activityInfo.name);
                    int i5 = resolveInfo2.match;
                    if (i5 > i3) {
                        i3 = i5;
                    }
                }
                if (z2) {
                    getPackageManager().addPreferredActivity(intentFilter, i3, componentNameArr, intent.getComponent());
                } else {
                    try {
                        AppGlobals.getPackageManager().setLastChosenActivity(intent, intent.resolveTypeIfNeeded(getContentResolver()), 65536, intentFilter, i3, intent.getComponent());
                    } catch (RemoteException e3) {
                        Log.d("ResolverActivity", "Error calling setLastChosenActivity\n" + e3);
                    }
                }
            }
        }
        if (intent != null) {
            startActivity(intent);
        }
    }

    public void m(ResolveInfo resolveInfo) {
        startActivity(new Intent().setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).setData(Uri.fromParts("package", resolveInfo.activityInfo.packageName, null)).addFlags(524288));
    }

    public void n(int i2, boolean z2) {
        if (isFinishing()) {
            return;
        }
        l(this.f959d.f(i2), this.f959d.intentForPosition(i2), z2);
        finish();
    }

    public void onButtonClick(View view) {
        n(this.f963h.getCheckedItemPosition(), view.getId() == 16909077);
        dismiss();
    }

    @Override // com.android.internal.app.AlertActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Intent intentJ = j();
        Set<String> categories = intentJ.getCategories();
        k(bundle, intentJ, getResources().getText((Intent.ACTION_MAIN.equals(intentJ.getAction()) && categories != null && categories.size() == 1 && categories.contains(Intent.CATEGORY_HOME)) ? 17040378 : 17040377), null, null, true);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        int checkedItemPosition = this.f963h.getCheckedItemPosition();
        boolean z2 = checkedItemPosition != -1;
        if (!this.f961f || (z2 && this.f969n == checkedItemPosition)) {
            n(i2, false);
            return;
        }
        this.f964i.setEnabled(z2);
        this.f965j.setEnabled(z2);
        if (z2) {
            this.f963h.smoothScrollToPosition(checkedItemPosition);
        }
        this.f969n = checkedItemPosition;
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        if (!this.f970o) {
            this.f971p.register(this, getMainLooper(), false);
            this.f970o = true;
        }
        this.f959d.c();
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        if (this.f961f) {
            int checkedItemPosition = this.f963h.getCheckedItemPosition();
            boolean z2 = checkedItemPosition != -1;
            this.f969n = checkedItemPosition;
            this.f964i.setEnabled(z2);
            this.f965j.setEnabled(z2);
            if (z2) {
                this.f963h.setSelection(checkedItemPosition);
            }
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.f970o) {
            this.f971p.unregister();
            this.f970o = false;
        }
        if ((getIntent().getFlags() & 268435456) == 0 || isChangingConfigurations()) {
            return;
        }
        finish();
    }
}
