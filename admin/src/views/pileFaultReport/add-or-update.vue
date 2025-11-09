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
                     <el-form-item label="报备人姓名" prop="reporterName">
                         <el-input v-model="formData.reporterName" placeholder="请输入报备人姓名" />
                     </el-form-item>
                 </el-col>
                 <el-col :span="12">
                     <el-form-item label="联系电话" prop="contactPhone">
                         <el-input v-model="formData.contactPhone" placeholder="请输入联系电话" />
                     </el-form-item>
                 </el-col>
                 <el-col :span="12">
                     <el-form-item label="故障描述" prop="faultDescription">
                         <el-input v-model="formData.faultDescription" placeholder="请输入故障描述" />
                     </el-form-item>
                 </el-col>
                 <el-form-item label="报备时间" prop="reportTime">
                     <el-date-picker type="datetime" placeholder="报备时间" v-model="formData.reportTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
                 </el-form-item>
                 <el-col :span="12">
                     <el-form-item label="处理状态待处理/已处理/已取消" prop="status">
                         <el-input v-model="formData.status" placeholder="请输入处理状态待处理/已处理/已取消" />
                     </el-form-item>
                 </el-col>
                 <el-col :span="12">
                     <el-form-item label="处理结果" prop="processResult">
                         <el-input v-model="formData.processResult" placeholder="请输入处理结果" />
                     </el-form-item>
                 </el-col>
                 <el-form-item label="处理时间" prop="processTime">
                     <el-date-picker type="datetime" placeholder="处理时间" v-model="formData.processTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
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
    reporterName: null,
    contactPhone: null,
    faultDescription: null,
    reportTime: null,
    status: null,
    processResult: null,
    processTime: null});

// 表单验证规则
const formRules = ref({
    pileId: [{ required: true, message: '关联的充电桩ID不能为空', trigger: 'blur' }],
    reporterName: [{ required: true, message: '报备人姓名不能为空', trigger: 'blur' }],
    contactPhone: [{ required: true, message: '联系电话不能为空', trigger: 'blur' }],
    faultDescription: [{ required: true, message: '故障描述不能为空', trigger: 'blur' }],
    status: [{ required: true, message: '处理状态待处理/已处理/已取消不能为空', trigger: 'blur' }],
    processResult: [{ required: true, message: '处理结果不能为空', trigger: 'blur' }],
});

//初始化
const init = (id) => {
  if (id) {
    request.get(`pileFaultReport/info/` + id).then(({ data }) => {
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

  const api = formData.value.id ? "pileFaultReport/update" : "pileFaultReport/save";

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
