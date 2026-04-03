package com.example.sistem_informasi_nilai_siswa.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.example.sistem_informasi_nilai_siswa.databinding.ItemDashboardBinding;

public class DashboardMenuAdapter extends BaseAdapter {

    private final Context context;
    private final String[] menus;
    private final int[] icons;

    public DashboardMenuAdapter(Context context, String[] menus, int[] icons) {
        this.context = context;
        this.menus = menus;
        this.icons = icons;
    }

    @Override
    public int getCount() {
        return menus.length;
    }

    @Override
    public Object getItem(int position) {
        return menus[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ItemDashboardBinding binding;
        if (convertView == null) {
            binding = ItemDashboardBinding.inflate(LayoutInflater.from(context), parent, false);
            convertView = binding.getRoot();
            convertView.setTag(binding);
        } else {
            binding = (ItemDashboardBinding) convertView.getTag();
        }

        binding.tvTitle.setText(menus[position]);
        binding.ivIcon.setImageResource(icons[position]);

        return convertView;
    }
}
