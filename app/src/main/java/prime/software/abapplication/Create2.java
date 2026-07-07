package prime.software.abapplication;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class Create2 extends Fragment {

    Button datebtn,crbtn2;
    TextView datetex;
    TextView textViewGender;
    Context context;

    String[] months = {"JAN","FEB","MAR","APR","MAY","JUNE","JULY","AUG","SEPT", "OCT", "NOV", "DEC"};
    String[] days = {"MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN"};

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_create2, container, false);
        context = view.getContext();
        datebtn = view.findViewById(R.id.datebtn);
        crbtn2 = view.findViewById(R.id.crbtn2);
        datetex = view.findViewById(R.id.datetex);
        textViewGender = view.findViewById(R.id.textViewGender);


        crbtn2.setEnabled(false);

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                crbtn2.setEnabled(!datetex.getText().toString().trim().isEmpty() && !textViewGender.getText().toString().trim().isEmpty());
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        };
        datetex.addTextChangedListener(textWatcher);
        textViewGender.addTextChangedListener(textWatcher);

        datebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Datepicker();
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);
            }
        });

        textViewGender.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showGenderPickerDialog();
            }
        });
        crbtn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                requireActivity().getSupportFragmentManager().beginTransaction().replace(R.id.framelayout,new Create3()).addToBackStack(null).commit();
            }
        });

        return view;
    }

    private void showGenderPickerDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.popup, null);
        builder.setView(dialogView);

        RadioGroup radioGroupGender = dialogView.findViewById(R.id.radioGroupGender);
        Button buttonSelectGender = dialogView.findViewById(R.id.buttonSelectGender);

        AlertDialog dialog = builder.create();

        buttonSelectGender.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = radioGroupGender.getCheckedRadioButtonId();
                if (selectedId != -1) {
                    RadioButton selectedRadioButton = dialogView.findViewById(selectedId);
                    String selectedGender = selectedRadioButton.getText().toString();
                    textViewGender.setText(selectedGender);
                    Toast.makeText(context, "Selected Gender: " + selectedGender, Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                } else {
                    Toast.makeText(context, "No gender selected", Toast.LENGTH_SHORT).show();
                }
            }
        });

        dialog.show();
    }

    public void Datepicker() {
        Calendar cal = new GregorianCalendar();
        cal.setTime(new Date());

        DatePickerDialog dialog = new DatePickerDialog(context, AlertDialog.THEME_HOLO_LIGHT, new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                int dayofweek = cal.get(Calendar.DAY_OF_WEEK);
                String s = " " + day + "/" + months[month] + "/" + year;
                datetex.setText(s);
            }
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }
}
