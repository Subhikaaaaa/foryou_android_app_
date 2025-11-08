package com.example.forher.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.forher.R;

import java.util.ArrayList;
import java.util.List;

public class FAQActivity extends AppCompatActivity {
    
    private RecyclerView recyclerView;
    private FAQAdapter adapter;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faq);
        
        recyclerView = findViewById(R.id.recyclerViewFAQ);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        List<FAQItem> faqItems = new ArrayList<>();
        
        // Add FAQ items
        faqItems.add(new FAQItem("Dial 112", 
            "This is the main emergency number. Use this for any life-threatening situation requiring immediate police, fire, or medical assistance."));
        
        faqItems.add(new FAQItem("Police (100)", 
            "Call this number for police emergencies like crimes, theft, accidents, or when you need police protection."));
        
        faqItems.add(new FAQItem("Fire (101)", 
            "Use this number for fire emergencies, gas leaks, or when you see smoke or fire in your area."));
        
        faqItems.add(new FAQItem("Medical (102)", 
            "Call for medical emergencies like heart attacks, serious injuries, breathing problems, or when someone needs urgent medical help."));
        
        faqItems.add(new FAQItem("Disaster (108)", 
            "Call this number during natural disasters like floods, earthquakes, cyclones, or other major emergencies affecting your community."));
        
        faqItems.add(new FAQItem("Woman (1091)", 
            "This helpline is for women facing harassment, domestic violence, or any emergency situation where a woman needs immediate help."));
        
        faqItems.add(new FAQItem("Child (1098)", 
            "Call this number if you see a child in danger, being abused, lost, or in need of immediate protection and care."));
        
        faqItems.add(new FAQItem("Elderly (14567)", 
            "Use this number for senior citizen emergencies, elderly abuse, or when an elderly person needs urgent assistance."));
        
        faqItems.add(new FAQItem("Railway (139)", 
            "Call this number for railway-related emergencies, train accidents, issues in train stations, or railway safety concerns."));
        
        faqItems.add(new FAQItem("Track Me", 
            "This feature identifies your current location and sends it to your emergency contacts. Use it when you want to share your real-time location."));
        
        faqItems.add(new FAQItem("Police Near Me", 
            "This feature uses your location to find and show the nearest police station from your current position."));
        
        faqItems.add(new FAQItem("Emergency SOS", 
            "This is the main emergency button. When pressed, it immediately calls 112 and sends an SMS with your location to your emergency contact. USE THIS ONLY IN REAL EMERGENCIES."));
        
        adapter = new FAQAdapter(faqItems);
        recyclerView.setAdapter(adapter);
    }
    
    public static class FAQItem {
        private String title;
        private String description;
        
        public FAQItem(String title, String description) {
            this.title = title;
            this.description = description;
        }
        
        public String getTitle() {
            return title;
        }
        
        public String getDescription() {
            return description;
        }
    }
    
    private static class FAQAdapter extends RecyclerView.Adapter<FAQAdapter.ViewHolder> {
        private List<FAQItem> items;
        
        public FAQAdapter(List<FAQItem> items) {
            this.items = items;
        }
        
        @Override
        public ViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            android.view.View view = android.view.LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_faq, parent, false);
            return new ViewHolder(view);
        }
        
        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            FAQItem item = items.get(position);
            holder.textTitle.setText(item.getTitle());
            holder.textDescription.setText(item.getDescription());
        }
        
        @Override
        public int getItemCount() {
            return items.size();
        }
        
        public static class ViewHolder extends RecyclerView.ViewHolder {
            android.widget.TextView textTitle, textDescription;
            
            public ViewHolder(android.view.View itemView) {
                super(itemView);
                textTitle = itemView.findViewById(R.id.textTitle);
                textDescription = itemView.findViewById(R.id.textDescription);
            }
        }
    }
}

