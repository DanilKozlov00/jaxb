package com.ecarx.config_plugin.app.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.FragmentActivity;
import android.support.v4.content.LocalBroadcastManager;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import butterknife.BindView;
import com.ecarx.config_plugin.R2;
import com.ecarx.config_plugin.ReportService;
import com.ecarx.config_plugin.base.inter.LayoutId;
import com.ecarx.config_plugin.base.view.BaseFragment;

/* JADX INFO: loaded from: classes.dex */
@LayoutId(R2.layout.E)
public class ReportFragment extends BaseFragment {
    public static final String a = "Report";

    @BindView(2131492889)
    Button btn_report;
    private LocalReceiver d;

    @BindView(2131492971)
    TextView txt_result;

    @Override // com.ecarx.config_plugin.base.view.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.d = new LocalReceiver();
    }

    @Override // com.ecarx.config_plugin.base.view.BaseFragment, com.ecarx.config_plugin.base.inter.IUIInit
    public void b() {
        super.b();
        this.btn_report.setText(String.valueOf("click to report"));
        this.btn_report.setOnClickListener(new View.OnClickListener() { // from class: com.ecarx.config_plugin.app.view.ReportFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ReportFragment.this.j();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) ReportService.class);
            intent.putExtra(ReportService.a, true);
            activity.startService(intent);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.txt_result.setText("");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(ReportService.c);
            LocalBroadcastManager.getInstance(activity).registerReceiver(this.d, intentFilter);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            LocalBroadcastManager.getInstance(activity).unregisterReceiver(this.d);
        }
    }

    class LocalReceiver extends BroadcastReceiver {
        LocalReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String stringExtra;
            if (intent != null && (stringExtra = intent.getStringExtra(ReportService.b)) != null) {
                ReportFragment.this.txt_result.setText(stringExtra);
            }
        }
    }
}
