package com.example.stteam.Account;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.stteam.R;
import com.example.stteam.StTeam;
import com.example.stteam.databinding.ActivityRegisterBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class Register extends AppCompatActivity {

    TextInputEditText Email,Password,Cpassword;
    private FirebaseAuth mAuth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Email = findViewById(R.id.REmail);
        Password = findViewById(R.id.RPassword);
        Cpassword = findViewById(R.id.RCpassword);
    }



    public void onClick(View view){

        String UserEmail = Email.getText().toString().trim();
        String UserPassword = Password.getText().toString().trim();
        String UserCpassword = Cpassword.getText().toString().trim();

        Boolean Pass = UserPassword.length()>0;
        Boolean User = UserEmail.length()>0;
        Boolean Cpass = UserCpassword.length()>0;


        if (Pass.booleanValue() && User.booleanValue() && Cpass.booleanValue()){

            if (UserEmail.contains("@") && (UserEmail.endsWith(".com") || UserEmail.endsWith(".gh") )) {

                if (UserPassword.equals(UserCpassword) ) {



                        mAuth = FirebaseAuth.getInstance();
                        mAuth.createUserWithEmailAndPassword(UserEmail,UserPassword)
                                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                                    @Override
                                    public void onComplete(@NonNull Task<AuthResult> task) {
                                        if (task.isSuccessful()) {
                                            // Sign in success, update UI with the signed-in user's information

                                            FirebaseUser user = mAuth.getCurrentUser();
                                            Toast.makeText(Register.this,"Register Successfully", Toast.LENGTH_SHORT).show();
                                            updateUI(user);
                                        } else {
                                            // If sign in fails, display a message to the user.

                                            Toast.makeText(Register.this, String.valueOf(task.getException()), Toast.LENGTH_SHORT).show();
                                        }
                                    }
                                });




                } else {
                    Toast.makeText(this, "Password dont match", Toast.LENGTH_SHORT).show();
                }

            } else {

                Toast.makeText(this, "Type valid email", Toast.LENGTH_SHORT).show();
            }


        }else {


            Toast.makeText(this, "All field is required", Toast.LENGTH_SHORT).show();
        }

    }


    public void onStart() {
        super.onStart();
        // Check if user is signed in (non-null) and update UI accordingly.
        try {
            FirebaseUser currentUser = mAuth.getCurrentUser();
            updateUI(currentUser);
        } catch (Exception e) {
            Toast.makeText(this, e.toString(), Toast.LENGTH_SHORT).show();
        }
    }

    private void updateUI(FirebaseUser currentUser) {

        try {
            Intent object  = new Intent(getApplicationContext(), StTeam.class);
            startActivity(object);
        } catch (Exception e) {
            Toast.makeText(this, e.toString(), Toast.LENGTH_SHORT).show();
        }
    }
}