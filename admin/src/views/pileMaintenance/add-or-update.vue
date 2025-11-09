<template>
  <div class="form-container">
    <!-- 表单 -->
    <el-form ref="formRef" :model="formData" label-width="120px" :rules="formRules">

     <el-row :span="24">

                          <el-col :span="12">
                     <el-form-item label="关联的充电桩ID" prop="pileId">
                         <el-input v-model="formData.pileId" placeholder="请输入关联的充电桩ID" />
                     </el-form-item>
                 </el-col>
                 <el-col :span="12">
                     <el-form-item label="维护人员" prop="maintainer">
                         <el-input v-model="formData.maintainer" placeholder="请输入维护人员" />
                     </el-form-item>
                 </el-col>
                 <el-form-item label="维护时间" prop="maintenanceTime">
                     <el-date-picker type="datetime" placeholder="维护时间" v-model="formData.maintenanceTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
                 </el-form-item>
                 <el-col :span="12">
                     <el-form-item label="维护内容" prop="maintenanceContent">
                         <el-input v-model="formData.maintenanceContent" placeholder="请输入维护内容" />
                     </el-form-item>
                 </el-col>
                 <el-form-item label="下次维护日期" prop="nextMaintenanceDate">
                     <el-date-picker type="datetime" placeholder="下次维护日期" v-model="formData.nextMaintenanceDate" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
                 </el-form-item>


     </el-row>

      <!-- 操作按钮 -->
      <el-form-item>
        <el-button type="primary" @click="handleSubmit">保存</el-button>
        <el-button @click="handleCancel">取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref } from "vue";
import { ElMessage } from "element-plus";
import request from "@/utils/request";
const formRef = ref(null);
//事件
const emit = defineEmits(["handleSuccess"]);
// 表单数据
const formData = ref({
    id: null,
    pileId: null,
    maintainer: null,
    maintenanceTime: null,
    maintenanceContent: null,
    nextMaintenanceDate: null});

// 表单验证规则
const formRules = ref({
    pileId: [{ required: true, message: '关联的充电桩ID不能为空', trigger: 'blur' }],
    maintainer: [{ required: true, message: '维护人员不能为空', trigger: 'blur' }],
    maintenanceContent: [{ required: true, message: '维护内容不能为空', trigger: 'blur' }],
});

//初始化
const init = (id) => {
  if (id) {
    request.get(`pileMaintenance/info/` + id).then(({ data }) => {
      formData.value = data;
    });
  }
};

//富文本编辑器文本变化
const editorChange = (field,$event) => {
  formData.value[field] = $event;
};
//图片上传
const pictureUploadChange = (field,$event) => {
    formData.value[field] = $event;
};
// 提交表单
const handleSubmit = async () => {
  await formRef?.value.validate();

  const api = formData.value.id ? "pileMaintenance/update" : "pileMaintenance/save";

  request.post(api, formData.value).then(() => {
    ElMessage.success("保存成功");
    emit("handleSuccess");
  });
};

// 取消
const handleCancel = () => {
  emit("handleSuccess");
};

defineExpose({
  init,
});
</script>

<style lang="scss" scoped></style>
