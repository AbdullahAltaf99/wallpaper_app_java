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


public class Create4 extends Fragment {

    Button crbtn4;
    EditText enterpassword,confirmpassword;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_create4, container, false);
        crbtn4 = view.findViewById(R.id.crbtn4);
        enterpassword = view.findViewById(R.id.enterpassword);
        confirmpassword = view.findViewById(R.id.confirmpassword);

        crbtn4.setEnabled(false);

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                crbtn4.setEnabled(!enterpassword.getText().toString().trim().isEmpty()&& !confirmpassword.getText().toString().trim().isEmpty());
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        };
        enterpassword.addTextChangedListener(textWatcher);
        confirmpassword.addTextChangedListener(textWatcher);

        crbtn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getParentFragmentManager().beginTransaction().replace(R.id.framelayout,new Profile()).addToBackStack(null).commit();
            }
        });
        return view;
    }
}