package com.example.sistem_informasi_nilai_siswa.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.sistem_informasi_nilai_siswa.databinding.ItemEmployeeBinding;
import com.example.sistem_informasi_nilai_siswa.model.Employee;
import java.util.ArrayList;
import java.util.List;

public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.ViewHolder> {

    private List<Employee> list = new ArrayList<>();
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Employee employee);
    }

    public EmployeeAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setList(List<Employee> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemEmployeeBinding binding = ItemEmployeeBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(list.get(position));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemEmployeeBinding binding;

        ViewHolder(ItemEmployeeBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
            binding.getRoot().setOnClickListener(v -> {
                int pos = getAdapterPosition();
                if (pos != RecyclerView.NO_POSITION) {
                    listener.onItemClick(list.get(pos));
                }
            });
        }

        void bind(Employee employee) {
            binding.tvName.setText(employee.getName());
            binding.tvNipRole.setText("NIP: " + employee.getNip() + " | " + employee.getRole());
            binding.tvPhone.setText(employee.getPhoneNumber());
        }
    }
}
