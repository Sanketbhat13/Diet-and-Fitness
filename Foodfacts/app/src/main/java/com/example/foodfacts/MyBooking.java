package com.example.foodfacts;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;


public class MyBooking extends Fragment {

    private static final String SHARED_PREFS = "my_shared_prefs";
    private static final String EMAIL_KEY = "email";
    private static final String AREA_KEY = "area";
    FirebaseFirestore db;
    FirebaseUser auth;

    RecyclerView recyclerView;
    MyseggationAdapter myseggationAdapter;
    List<Mysegationmodel> mysegationmodelList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root =inflater.inflate(R.layout.fragment_my_booking, container, false);
        db =FirebaseFirestore.getInstance();
        auth= FirebaseAuth.getInstance().getCurrentUser();
        recyclerView=root.findViewById(R.id.myacceptrec);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        LocalBroadcastManager.getInstance(getContext());
        //  .registerReceiver(mMessageReceiver,new IntentFilter("MyTotalAmount"));

        mysegationmodelList = new ArrayList<>();
        myseggationAdapter = new MyseggationAdapter(getContext(),mysegationmodelList);
        recyclerView.setAdapter(myseggationAdapter);

        db.collection("OurSegation").whereEqualTo("user",auth.getEmail())
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult() ){
                                Mysegationmodel acceptedmodel = document.toObject(Mysegationmodel.class);
                                mysegationmodelList.add(acceptedmodel);
                                // product_adapter.notifyDataSetChanged();
                                myseggationAdapter.notifyDataSetChanged();
                            }
                        }else {
                            Toast.makeText(getContext(), "Error", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

      /*  }else {

        }if(auth==null) {
            Intent intent = new Intent(getContext(), Login_Page.class);
            startActivity(intent);
            getActivity().finish();

        }
*/


        return root;
    }
}