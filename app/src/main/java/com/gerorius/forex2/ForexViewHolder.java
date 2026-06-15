package com.gerorius.forex2;

import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class ForexViewHolder extends RecyclerView.ViewHolder {
    public TextView _kodeTextView, _kursTextView, _namaTextView;
    public ForexViewHolder(View itemView) {
        super(itemView);

        _kodeTextView = itemView.findViewById(R.id.kodeTextView);
        _kursTextView = itemView.findViewById(R.id.kursTextView);
        _namaTextView = itemView.findViewById(R.id.namaTextView);
    }
}
