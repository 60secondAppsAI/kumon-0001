<template> 


    <div>
        <div class="row card-container">
            <div class="col classSession-card" v-for="classSession in classSessions" :key="classSession.classSessionId">
                <div class="classSession-info">
                
                         <div class="classSession-image">
                            <img :src="require('@/assets/a01.png')" alt="ClassSession image" class="classSession-img" />
                        </div>

        		<div class="classSession-name"><a :href="'#classSession/' +  classSession.classSessionId"  target="_blank" class="classSession-link">{{ classSession.sessionDate }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        classSessions: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.classSession-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.classSession-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.classSession-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.classSession-info {
    margin-top: 0px;
}

.classSession-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.classSession-details p {
    margin-top: 0px;
    text-align: left;
}

.classSession-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.classSession-image {
	height: 200px;

}

.classSession-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
