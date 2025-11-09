<template>
  <div class="form-container">
    <!-- 表单 -->
    <el-form ref="formRef" :model="formData" label-width="120px" :rules="formRules">

     <el-row :span="24">

                          <el-col :span="12">
                     <el-form-item label="用户ID" prop="userId">
                         <el-input v-model="formData.userId" placeholder="请输入用户ID" />
                     </el-form-item>
                 </el-col>
                 <el-col :span="12">
                     <el-form-item label="充电桩ID" prop="pileId">
                         <el-input v-model="formData.pileId" placeholder="请输入充电桩ID" />
                     </el-form-item>
                 </el-col>
                 <el-col :span="12">
                     <el-form-item label="用电量度" prop="consumption">
                         <el-input v-model="formData.consumption" placeholder="请输入用电量度" />
                     </el-form-item>
                 </el-col>
                 <el-form-item label="充电开始时间" prop="startTime">
                     <el-date-picker type="datetime" placeholder="充电开始时间" v-model="formData.startTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
                 </el-form-item>
                 <el-form-item label="充电结束时间" prop="endTime">
                     <el-date-picker type="datetime" placeholder="充电结束时间" v-model="formData.endTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
                 </el-form-item>
                 <el-form-item label="记录创建时间" prop="createTime">
                     <el-date-picker type="datetime" placeholder="记录创建时间" v-model="formData.createTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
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
    userId: null,
    pileId: null,
    consumption: null,
    startTime: null,
    endTime: null,
    createTime: null});

// 表单验证规则
const formRules = ref({
    userId: [{ required: true, message: '用户ID不能为空', trigger: 'blur' }],
    pileId: [{ required: true, message: '充电桩ID不能为空', trigger: 'blur' }],
    consumption: [{ required: true, message: '用电量度不能为空', trigger: 'blur' }],
});

//初始化
const init = (id) => {
  if (id) {
    request.get(`powerConsumption/info/` + id).then(({ data }) => {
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

  const api = formData.value.id ? "powerConsumption/update" : "powerConsumption/save";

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
