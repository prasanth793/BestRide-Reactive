package com.service.bestride.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalTime;

@Document("employees")
public class Employees {

        @Id
        @Field("_id")
        private String id;

        @Field("emp_id")
        private Integer employeeId;

        @Field("emp_name")
        private String employeeName;

        @Field("joining_date")
        private String joiningDate;

        @Transient
        private LocalTime recordedTime;

        public Employees(String id, Integer employeeId, String employeeName, String joiningDate, LocalTime recordedTime) {
                this.id = id;
                this.employeeId = employeeId;
                this.employeeName = employeeName;
                this.joiningDate = joiningDate;
                this.recordedTime = recordedTime;
        }

        public Employees() {
        }

        public String getId() {
                return id;
        }

        public void setId(String id) {
                this.id = id;
        }

        public Integer getEmployeeId() {
                return employeeId;
        }

        public void setEmployeeId(Integer employeeId) {
                this.employeeId = employeeId;
        }

        public String getEmployeeName() {
                return employeeName;
        }

        public void setEmployeeName(String employeeName) {
                this.employeeName = employeeName;
        }

        public String getJoiningDate() {
                return joiningDate;
        }

        public void setJoiningDate(String joiningDate) {
                this.joiningDate = joiningDate;
        }

        public LocalTime getRecordedTime() {
                return recordedTime;
        }

        public void setRecordedTime(LocalTime recordedTime) {
                this.recordedTime = recordedTime;
        }
}
