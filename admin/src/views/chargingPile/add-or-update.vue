<template>
  <div class="form-container">
    <!-- 表单 -->
    <el-form ref="formRef" :model="formData" label-width="120px" :rules="formRules">

     <el-row :span="24">

                          <el-col :span="12">
                     <el-form-item label="充电桩编号" prop="pileCode">
                         <el-input v-model="formData.pileCode" placeholder="请输入充电桩编号" />
                     </el-form-item>
                 </el-col>
                 <el-col :span="12">
                     <el-form-item label="电压V" prop="voltage">
                         <el-input v-model="formData.voltage" placeholder="请输入电压V" />
                     </el-form-item>
                 </el-col>
                 <el-col :span="12">
                     <el-form-item label="电流A" prop="curren">
                         <el-input v-model="formData.curren" placeholder="请输入电流A" />
                     </el-form-item>
                 </el-col>
                 <el-col :span="12">
                     <el-form-item label="功率kW" prop="power">
                         <el-input v-model="formData.power" placeholder="请输入功率kW" />
                     </el-form-item>
                 </el-col>
                 <el-col :span="12">
                     <el-form-item label="运行状态故障/充电中/空闲" prop="status">
                         <el-input v-model="formData.status" placeholder="请输入运行状态故障/充电中/空闲" />
                     </el-form-item>
                 </el-col>
                 <el-col :span="12">
                     <el-form-item label="安装位置" prop="location">
                         <el-input v-model="formData.location" placeholder="请输入安装位置" />
                     </el-form-item>
                 </el-col>
                 <el-form-item label="创建时间" prop="createTime">
                     <el-date-picker type="datetime" placeholder="创建时间" v-model="formData.createTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
                 </el-form-item>
                 <el-form-item label="更新时间" prop="updateTime">
                     <el-date-picker type="datetime" placeholder="更新时间" v-model="formData.updateTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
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
    pileCode: null,
    voltage: null,
    curren: null,
    power: null,
    status: null,
    location: null,
    createTime: null,
    updateTime: null});

// 表单验证规则
const formRules = ref({
    pileCode: [{ required: true, message: '充电桩编号不能为空', trigger: 'blur' }],
    voltage: [{ required: true, message: '电压V不能为空', trigger: 'blur' }],
    curren: [{ required: true, message: '电流A不能为空', trigger: 'blur' }],
    power: [{ required: true, message: '功率kW不能为空', trigger: 'blur' }],
    status: [{ required: true, message: '运行状态故障/充电中/空闲不能为空', trigger: 'blur' }],
    location: [{ required: true, message: '安装位置不能为空', trigger: 'blur' }],
});

//初始化
const init = (id) => {
  if (id) {
    request.get(`chargingPile/info/` + id).then(({ data }) => {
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

  const api = formData.value.id ? "chargingPile/update" : "chargingPile/save";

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
