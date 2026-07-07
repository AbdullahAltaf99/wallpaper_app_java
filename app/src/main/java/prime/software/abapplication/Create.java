package prime.software.abapplication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


public class Create extends Fragment {
    Button crbtn1;
    EditText firstname,lastname;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view =  inflater.inflate(R.layout.fragment_create, container, false);
        crbtn1 = view.findViewById(R.id.crbtn1);
        firstname = view.findViewById(R.id.firstname);
        lastname = view.findViewById(R.id.lastname);

        crbtn1.setEnabled(false);

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                crbtn1.setEnabled(!firstname.getText().toString().trim().isEmpty() && !lastname.getText().toString().trim().isEmpty());
            }
            @Override
            public void afterTextChanged(Editable editable) {

            }
        };
        firstname.addTextChangedListener(textWatcher);
        lastname.addTextChangedListener(textWatcher);



        crbtn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                requireActivity().getSupportFragmentManager().beginTransaction().replace(R.id.framelayout,new Create2()).addToBackStack(null).commit();
            }
        });
        return view;
    }
}