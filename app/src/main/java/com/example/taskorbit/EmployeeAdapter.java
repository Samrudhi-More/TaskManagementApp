package com.example.taskorbit;

import android.view.*;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.taskorbit.R;
import com.example.taskorbit.Employee;
import java.util.*;

public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.ViewHolder> {

    List<Employee> list;
    List<Employee> fullList;

    public EmployeeAdapter(List<Employee> list) {
        this.list = list;
        fullList = new ArrayList<>(list);
    }

    public void filter(String text){
        list.clear();
        if(text.isEmpty()){
            list.addAll(fullList);
        } else {
            for(Employee e : fullList){
                if(e.getName().toLowerCase().contains(text.toLowerCase())){
                    list.add(e);
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Employee emp = list.get(position);
        holder.text1.setText(emp.getName());
        holder.text2.setText(emp.getEmail());
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView text1,text2;
        ViewHolder(View itemView){
            super(itemView);
            text1 = itemView.findViewById(android.R.id.text1);
            text2 = itemView.findViewById(android.R.id.text2);
        }
    }
}
